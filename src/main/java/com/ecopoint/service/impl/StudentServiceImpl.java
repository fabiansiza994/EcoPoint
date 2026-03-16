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

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentBadgeRepository studentBadgeRepository;
    private final BadgeRepository badgeRepository;

    private final EcoPointProperties ecoPointProperties;

    @Override
    public StudentProfileDTO getStudentProfile(String identification) {
        Student student = studentRepository.findByIdentification(identification)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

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

        return StudentProfileDTO.builder()
                .name(student.getName())
                .identification(student.getIdentification())
                .major(student.getMajor())
                .totalPoints(student.getTotalPoints())
                .totalBottles(student.getTotalBottles())
                .badges(badges)
                .nextBadgeProgress(nextBadgeProgress)
                .build();
    }

    @Override
    public List<StudentRankingDTO> getTopRanking() {

        int topLimit = ecoPointProperties.getRanking().getTopLimit();

        List<Student> students = studentRepository.findTopRankingStudents(PageRequest.of(0, topLimit));

        return students.stream()
                .map(student -> StudentRankingDTO.builder()
                        .name(student.getName())
                        .identification(student.getIdentification())
                        .major(student.getMajor())
                        .totalPoints(student.getTotalPoints())
                        .totalBottles(student.getTotalBottles())
                        .build())
                .collect(Collectors.toList());
    }

    private NextBadgeProgressDTO buildNextBadgeProgress(Student student) {

        Optional<Badge> optionalNextBadge =
                badgeRepository.findFirstByRequiredBottlesGreaterThanAndActiveTrueOrderByRequiredBottlesAsc(
                        student.getTotalBottles()
                );

        if (!optionalNextBadge.isPresent()) {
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

        return NextBadgeProgressDTO.builder()
                .code(nextBadge.getCode())
                .name(nextBadge.getName())
                .description(nextBadge.getDescription())
                .requiredBottles(requiredBottles)
                .currentBottles(currentBottles)
                .remainingBottles(remainingBottles)
                .progressPercentage(progressPercentage)
                .imageBase64(nextBadge.getImageBase64())
                .build();
    }

}