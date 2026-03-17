package com.ecopoint.service.impl;

import com.ecopoint.entity.Badge;
import com.ecopoint.entity.Student;
import com.ecopoint.entity.StudentBadge;
import com.ecopoint.repository.BadgeRepository;
import com.ecopoint.repository.StudentBadgeRepository;
import com.ecopoint.repository.StudentRepository;
import com.ecopoint.service.BadgeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BadgeServiceImpl implements BadgeService {

    private final BadgeRepository badgeRepository;
    private final StudentBadgeRepository studentBadgeRepository;
    private final StudentRepository studentRepository;

    @Override
    public void assignBadges(Student student) {
        log.info("Asignando insignias al estudiante identificacion={} botellas={}",
                student.getIdentification(), student.getTotalBottles());

        List<Badge> availableBadges =
                badgeRepository.findByRequiredBottlesLessThanEqualAndActiveTrue(
                        student.getTotalBottles()
                );

        int assignedCount = 0;

        for (Badge badge : availableBadges) {

            boolean alreadyAssigned =
                    studentBadgeRepository.existsByStudentAndBadge(student, badge);

            if (!alreadyAssigned) {
                StudentBadge studentBadge = new StudentBadge();
                studentBadge.setStudent(student);
                studentBadge.setBadge(badge);
                studentBadgeRepository.save(studentBadge);
                assignedCount++;
            }
        }

        log.info("Asignacion de insignias completada. identificacion={} nuevasInsignias={}",
                student.getIdentification(), assignedCount);
    }

    @Override
    public List<Badge> getBadgesByStudentIdentification(String identification) {
        log.info("Consultando insignias por identificacion={}", identification);
        Student student = studentRepository.findByIdentification(identification)
                .orElseThrow(() -> {
                    log.error("No se encontro estudiante para identificacion={}", identification);
                    return new IllegalArgumentException("Student not found");
                });

        List<StudentBadge> studentBadges = studentBadgeRepository.findByStudent(student);

        List<Badge> badges = new ArrayList<>();
        for (StudentBadge studentBadge : studentBadges) {
            badges.add(studentBadge.getBadge());
        }

        log.info("Insignias del estudiante obtenidas con exito. identificacion={} total={}", identification, badges.size());
        return badges;
    }

    @Override
    public List<Badge> getAvailableBadges() {
        List<Badge> badges = badgeRepository.findByActiveTrue();
        log.info("Insignias disponibles obtenidas con exito. total={}", badges.size());
        return badges;
    }

    @Override
    public Badge createBadge(String code, String name, String description, Integer requiredBottles, MultipartFile image) {
        log.info("Creando insignia. code={} requiredBottles={}", code, requiredBottles);
        if (badgeRepository.existsByCode(code)) {
            log.error("No se puede crear insignia. code={} ya existe", code);
            throw new IllegalArgumentException("Badge code already exists");
        }

        String imageBase64 = convertToBase64(image);

        Badge badge = new Badge();
        badge.setCode(code);
        badge.setName(name);
        badge.setDescription(description);
        badge.setRequiredBottles(requiredBottles);
        badge.setActive(true);
        badge.setImageBase64(imageBase64);

        Badge savedBadge = badgeRepository.save(badge);
        log.info("Insignia creada con exito. code={} id={}", savedBadge.getCode(), savedBadge.getId());
        return savedBadge;
    }

    private String convertToBase64(MultipartFile image) {
        try {
            return Base64.getEncoder().encodeToString(image.getBytes());
        } catch (IOException e) {
            log.error("Error convirtiendo imagen a Base64: {}", e.getMessage(), e);
            throw new IllegalArgumentException("Error converting image to Base64", e);
        }
    }
}