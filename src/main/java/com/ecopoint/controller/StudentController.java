package com.ecopoint.controller;

import com.ecopoint.controller.api.StudentApi;
import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;
import com.ecopoint.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController implements StudentApi {

    private final StudentService studentService;

    @GetMapping("/status")
    @Override
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("service", "students");
        payload.put("status", "UP");
        payload.put("timestamp", OffsetDateTime.now().toString());
        log.info("Estado de modulo students consultado: {}", payload);
        return ResponseEntity.ok(payload);
    }

    @GetMapping("/identify/{identification}")
    @Override
    public ResponseEntity<StudentProfileDTO> identifyStudent(
            @PathVariable String identification) {
        try {
            StudentProfileDTO profile = studentService.getStudentProfile(identification);
            log.info("Perfil consultado con exito para identificacion={}", identification);
            return ResponseEntity.ok(profile);
        } catch (Exception ex) {
            log.error("Error consultando perfil para identificacion={}: {}", identification, ex.getMessage(), ex);
            throw ex;
        }
    }

    @GetMapping("/ranking")
    @Override
    public ResponseEntity<List<StudentRankingDTO>> getTopRanking() {
        try {
            List<StudentRankingDTO> ranking = studentService.getTopRanking();
            log.info("Ranking consultado con exito. Total estudiantes={}", ranking.size());
            return ResponseEntity.ok(ranking);
        } catch (Exception ex) {
            log.error("Error consultando ranking: {}", ex.getMessage(), ex);
            throw ex;
        }
    }
}