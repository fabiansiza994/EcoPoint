package com.ecopoint.controller;

import com.ecopoint.entity.Badge;
import com.ecopoint.service.BadgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/badges")
@RequiredArgsConstructor
public class BadgeController {

    private final BadgeService badgeService;

    @GetMapping("/student/{identification}")
    public List<Badge> getStudentBadges(@PathVariable String identification) {
        return badgeService.getBadgesByStudentIdentification(identification);
    }

    @GetMapping
    public List<Badge> getAvailableBadges() {
        return badgeService.getAvailableBadges();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Badge> createBadge(
            @RequestParam String code,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam Integer requiredBottles,
            @RequestParam MultipartFile image) {

        Badge badge = badgeService.createBadge(code, name, description, requiredBottles, image);
        return ResponseEntity.ok(badge);
    }
}