package com.ecopoint.service;

import com.ecopoint.config.EcoPointProperties;
import com.ecopoint.entity.BottleDeposit;
import com.ecopoint.entity.PointTransaction;
import com.ecopoint.entity.Student;
import com.ecopoint.entity.dto.BottleDepositRequestDTO;
import com.ecopoint.entity.dto.BottleDepositResponseDTO;
import com.ecopoint.entity.enums.DepositStatus;
import com.ecopoint.entity.enums.PointTransactionSource;
import com.ecopoint.entity.enums.PointTransactionType;
import com.ecopoint.exception.DepositCooldownException;
import com.ecopoint.repository.BottleDepositRepository;
import com.ecopoint.repository.PointTransactionRepository;
import com.ecopoint.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class BottleDepositService {

    private final StudentRepository studentRepository;
    private final BottleDepositRepository bottleDepositRepository;
    private final PointTransactionRepository pointTransactionRepository;
    private final PointCalculatorService pointCalculatorService;

    private final EcoPointProperties ecoPointProperties;
    private final BadgeService badgeService;

    @Transactional
    public BottleDepositResponseDTO registerDeposit(BottleDepositRequestDTO requestDTO) {
        log.info("Iniciando registro de deposito. identificacion={} dispositivo={} material={} cantidad={}",
                requestDTO.getIdentification(), requestDTO.getDeviceId(), requestDTO.getMaterialType(), requestDTO.getBottleCount());

        validateDepositCooldown(requestDTO.getDeviceId());

        Student student;

        if (Boolean.TRUE.equals(requestDTO.getAnonymousDeposit())) {
            student = studentRepository.findByIdentification(requestDTO.getIdentification())
                    .orElseThrow(() -> {
                        log.error("No existe estudiante anonimo por defecto para identificacion={}", requestDTO.getIdentification());
                        return new IllegalArgumentException("Default anonymous student not found");
                    });
        } else {
            if (requestDTO.getIdentification() == null || requestDTO.getIdentification().trim().isEmpty()) {
                log.error("Deposito identificado sin identificacion. dispositivo={}", requestDTO.getDeviceId());
                throw new IllegalArgumentException("Identification is required for identified deposits");
            }

            student = studentRepository.findByIdentification(requestDTO.getIdentification())
                    .orElseThrow(() -> {
                        log.error("Estudiante no encontrado para identificacion={}", requestDTO.getIdentification());
                        return new IllegalArgumentException("Student not found");
                    });
        }

        int earnedPoints = pointCalculatorService.calculatePoints(
                requestDTO.getMaterialType(),
                requestDTO.getBottleCount()
        );

        BottleDeposit deposit = new BottleDeposit();
        deposit.setStudent(student);
        deposit.setMaterialType(requestDTO.getMaterialType());
        deposit.setBottleCount(requestDTO.getBottleCount());
        deposit.setPointsEarned(earnedPoints);
        deposit.setAnonymousDeposit(requestDTO.getAnonymousDeposit());
        deposit.setDeviceId(requestDTO.getDeviceId());
        deposit.setStatus(DepositStatus.VALIDATED);

        bottleDepositRepository.save(deposit);

        PointTransaction transaction = new PointTransaction();
        transaction.setStudent(student);
        transaction.setPoints(earnedPoints);
        transaction.setType(PointTransactionType.EARN);
        transaction.setSource(PointTransactionSource.BOTTLE_DEPOSIT);
        transaction.setBottleDeposit(deposit);
        transaction.setDescription(Boolean.TRUE.equals(requestDTO.getAnonymousDeposit())
                ? "Points earned from anonymous deposit"
                : "Points earned for bottle deposit");

        pointTransactionRepository.save(transaction);

        student.addBottles(requestDTO.getBottleCount());
        student.applyTransaction(transaction);

        studentRepository.save(student);

        badgeService.assignBadges(student);

        log.info("Deposito registrado correctamente. identificacion={} puntosGanados={} totalPuntos={} totalBotellas={}",
                student.getIdentification(), earnedPoints, student.getTotalPoints(), student.getTotalBottles());

        return BottleDepositResponseDTO.builder()
                .studentName(student.getName())
                .identification(student.getIdentification())
                .materialType(requestDTO.getMaterialType().name())
                .bottleCount(requestDTO.getBottleCount())
                .earnedPoints(earnedPoints)
                .totalPoints(student.getTotalPoints())
                .totalBottles(student.getTotalBottles())
                .message("Deposit registered successfully")
                .build();
    }

    private void validateDepositCooldown(String deviceId) {
        bottleDepositRepository.findTopByDeviceIdOrderByDepositDateDesc(deviceId)
                .ifPresent(lastDeposit -> {
                    long cooldownSeconds = ecoPointProperties.getDeposit().getCooldownSeconds();

                    LocalDateTime nextAllowedTime = lastDeposit.getDepositDate().plusSeconds(cooldownSeconds);

                    if (LocalDateTime.now().isBefore(nextAllowedTime)) {
                        long remainingSeconds = Duration.between(LocalDateTime.now(), nextAllowedTime).getSeconds();

                        if (remainingSeconds < 1) {
                            remainingSeconds = 1;
                        }

                        log.error("Cooldown activo para dispositivo={}. Restan {} segundos", deviceId, remainingSeconds);

                        throw new DepositCooldownException(
                                "A new deposit can only be made every " + cooldownSeconds + " seconds",
                                remainingSeconds
                        );
                    }
                });

        log.info("Cooldown validado para dispositivo={}", deviceId);
    }

}