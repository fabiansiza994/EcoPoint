package com.ecopoint.controller;

import com.ecopoint.controller.api.BadgeApi;
import com.ecopoint.entity.Badge;
import com.ecopoint.service.BadgeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class BadgeController implements BadgeApi {

    private final BadgeService badgeService;

    @GetMapping("/status")
    @Override
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("service", "badges");
        payload.put("status", "UP");
        payload.put("timestamp", OffsetDateTime.now().toString());
        log.info("Estado de modulo badges consultado: {}", payload);
        return ResponseEntity.ok(payload);
    }

    @GetMapping("/student/{identification}")
    @Override
    public List<Badge> getStudentBadges(@PathVariable String identification) {
        try {
            List<Badge> badges = badgeService.getBadgesByStudentIdentification(identification);
            log.info("Insignias de estudiante consultadas con exito. identificacion={} total={}", identification, badges.size());
            return badges;
        } catch (Exception ex) {
            log.error("Error consultando insignias de estudiante identificacion={}: {}", identification, ex.getMessage(), ex);
            throw ex;
        }
    }

    @GetMapping
    @Override
    public List<Badge> getAvailableBadges() {
        try {
            List<Badge> badges = badgeService.getAvailableBadges();
            log.info("Insignias disponibles consultadas con exito. total={}", badges.size());
            return badges;
        } catch (Exception ex) {
            log.error("Error consultando insignias disponibles: {}", ex.getMessage(), ex);
            throw ex;
        }
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Override
    public ResponseEntity<Badge> createBadge(
            @RequestParam String code,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam Integer requiredBottles,
            @RequestParam MultipartFile image) {
        try {
            Badge badge = badgeService.createBadge(code, name, description, requiredBottles, image);
            log.info("Insignia creada con exito. code={} requiredBottles={}", code, requiredBottles);
            return ResponseEntity.ok(badge);
        } catch (Exception ex) {
            log.error("Error creando insignia code={}: {}", code, ex.getMessage(), ex);
            throw ex;
        }
    }
}