package com.ecopoint.controller;

import com.ecopoint.controller.api.BadgeApi;
import com.ecopoint.entity.Badge;
import com.ecopoint.service.BadgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/badges")
@RequiredArgsConstructor
public class BadgeController implements BadgeApi {

    private final BadgeService badgeService;

    @GetMapping("/status")
    @Override
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("service", "badges");
        payload.put("status", "UP");
        payload.put("timestamp", OffsetDateTime.now().toString());
        return ResponseEntity.ok(payload);
    }

    @GetMapping("/student/{identification}")
    @Override
    public List<Badge> getStudentBadges(@PathVariable String identification) {
        return badgeService.getBadgesByStudentIdentification(identification);
    }

    @GetMapping
    @Override
    public List<Badge> getAvailableBadges() {
        return badgeService.getAvailableBadges();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Override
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