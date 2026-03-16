package com.ecopoint.service.impl;

import com.ecopoint.entity.Badge;
import com.ecopoint.entity.Student;
import com.ecopoint.entity.StudentBadge;
import com.ecopoint.repository.BadgeRepository;
import com.ecopoint.repository.StudentBadgeRepository;
import com.ecopoint.repository.StudentRepository;
import com.ecopoint.service.BadgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BadgeServiceImpl implements BadgeService {

    private final BadgeRepository badgeRepository;
    private final StudentBadgeRepository studentBadgeRepository;
    private final StudentRepository studentRepository;

    @Override
    public void assignBadges(Student student) {
        List<Badge> availableBadges =
                badgeRepository.findByRequiredBottlesLessThanEqualAndActiveTrue(
                        student.getTotalBottles()
                );

        for (Badge badge : availableBadges) {

            boolean alreadyAssigned =
                    studentBadgeRepository.existsByStudentAndBadge(student, badge);

            if (!alreadyAssigned) {
                StudentBadge studentBadge = new StudentBadge();
                studentBadge.setStudent(student);
                studentBadge.setBadge(badge);
                studentBadgeRepository.save(studentBadge);
            }
        }
    }

    @Override
    public List<Badge> getBadgesByStudentIdentification(String identification) {
        Student student = studentRepository.findByIdentification(identification)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        List<StudentBadge> studentBadges = studentBadgeRepository.findByStudent(student);

        List<Badge> badges = new ArrayList<>();
        for (StudentBadge studentBadge : studentBadges) {
            badges.add(studentBadge.getBadge());
        }

        return badges;
    }

    @Override
    public List<Badge> getAvailableBadges() {
        return badgeRepository.findByActiveTrue();
    }

    @Override
    public Badge createBadge(String code, String name, String description, Integer requiredBottles, MultipartFile image) {
        if (badgeRepository.existsByCode(code)) {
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

        return badgeRepository.save(badge);
    }

    private String convertToBase64(MultipartFile image) {
        try {
            return Base64.getEncoder().encodeToString(image.getBytes());
        } catch (IOException e) {
            throw new IllegalArgumentException("Error converting image to Base64", e);
        }
    }
}