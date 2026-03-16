package com.ecopoint.service;

import com.ecopoint.entity.Badge;
import com.ecopoint.entity.Student;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface BadgeService {
    void assignBadges(Student student);
    List<Badge> getBadgesByStudentIdentification(String identification);
    List<Badge> getAvailableBadges();
    Badge createBadge(String code,
                      String name,
                      String description,
                      Integer requiredBottles,
                      MultipartFile image);
}
