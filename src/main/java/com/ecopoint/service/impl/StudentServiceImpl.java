package com.ecopoint.service.impl;

import com.ecopoint.config.EcoPointProperties;
import com.ecopoint.entity.Badge;
import com.ecopoint.entity.Student;
import com.ecopoint.entity.StudentBadge;
import com.ecopoint.entity.dto.BadgeDTO;
import com.ecopoint.entity.dto.NextBadgeProgressDTO;
import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;
import com.ecopoint.repository.BadgeRepository;
import com.ecopoint.repository.StudentBadgeRepository;
import com.ecopoint.repository.StudentRepository;
import com.ecopoint.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentBadgeRepository studentBadgeRepository;
    private final BadgeRepository badgeRepository;

    private final EcoPointProperties ecoPointProperties;

    @Override
    public StudentProfileDTO getStudentProfile(String identification) {
        log.info("Consultando perfil de estudiante. identificacion={}", identification);
        Student student = studentRepository.findByIdentification(identification)
                .orElseThrow(() -> {
                    log.error("No se encontro estudiante con identificacion={}", identification);
                    return new IllegalArgumentException("Student not found");
                });

        List<StudentBadge> studentBadges = studentBadgeRepository.findByStudent(student);

        List<BadgeDTO> badges = studentBadges.stream()
                .map(studentBadge -> BadgeDTO.builder()
                        .code(studentBadge.getBadge().getCode())
                        .name(studentBadge.getBadge().getName())
                        .description(studentBadge.getBadge().getDescription())
                        .imageBase64(studentBadge.getBadge().getImageBase64())
                        .build())
                .collect(Collectors.toList());

        NextBadgeProgressDTO nextBadgeProgress = buildNextBadgeProgress(student);

        StudentProfileDTO profileDTO = StudentProfileDTO.builder()
                .name(student.getName())
                .identification(student.getIdentification())
                .major(student.getMajor())
                .totalPoints(student.getTotalPoints())
                .totalBottles(student.getTotalBottles())
                .badges(badges)
                .nextBadgeProgress(nextBadgeProgress)
                .build();

        log.info("Perfil obtenido con exito. identificacion={} puntos={} botellas={} badges={}",
                identification, profileDTO.getTotalPoints(), profileDTO.getTotalBottles(), badges.size());
        return profileDTO;
    }

    @Override
    public List<StudentRankingDTO> getTopRanking() {
        log.info("Consultando ranking de estudiantes");

        int topLimit = ecoPointProperties.getRanking().getTopLimit();

        List<Student> students = studentRepository.findTopRankingStudents(PageRequest.of(0, topLimit));

        List<StudentRankingDTO> ranking = students.stream()
                .map(student -> StudentRankingDTO.builder()
                        .name(student.getName())
                        .identification(student.getIdentification())
                        .major(student.getMajor())
                        .totalPoints(student.getTotalPoints())
                        .totalBottles(student.getTotalBottles())
                        .build())
                .collect(Collectors.toList());

        log.info("Ranking obtenido con exito. limite={} total={}", topLimit, ranking.size());
        return ranking;
    }

    private NextBadgeProgressDTO buildNextBadgeProgress(Student student) {

        Optional<Badge> optionalNextBadge =
                badgeRepository.findFirstByRequiredBottlesGreaterThanAndActiveTrueOrderByRequiredBottlesAsc(
                        student.getTotalBottles()
                );

        if (!optionalNextBadge.isPresent()) {
            log.info("El estudiante identificacion={} no tiene siguiente insignia activa", student.getIdentification());
            return null;
        }

        Badge nextBadge = optionalNextBadge.get();

        int currentBottles = student.getTotalBottles();
        int requiredBottles = nextBadge.getRequiredBottles();
        int remainingBottles = requiredBottles - currentBottles;

        int progressPercentage = 0;
        if (requiredBottles > 0) {
            progressPercentage = (currentBottles * 100) / requiredBottles;
            if (progressPercentage > 100) {
                progressPercentage = 100;
            }
        }

        NextBadgeProgressDTO progressDTO = NextBadgeProgressDTO.builder()
                .code(nextBadge.getCode())
                .name(nextBadge.getName())
                .description(nextBadge.getDescription())
                .requiredBottles(requiredBottles)
                .currentBottles(currentBottles)
                .remainingBottles(remainingBottles)
                .progressPercentage(progressPercentage)
                .imageBase64(nextBadge.getImageBase64())
                .build();

        log.info("Progreso de siguiente insignia calculado. identificacion={} badge={} progreso={}%%",
                student.getIdentification(), nextBadge.getCode(), progressPercentage);
        return progressDTO;
    }

}