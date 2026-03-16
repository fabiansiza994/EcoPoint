package com.ecopoint.controller;

import com.ecopoint.controller.api.StudentApi;
import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;
import com.ecopoint.service.StudentService;
import lombok.RequiredArgsConstructor;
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
public class StudentController implements StudentApi {

    private final StudentService studentService;

    @GetMapping("/status")
    @Override
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("service", "students");
        payload.put("status", "UP");
        payload.put("timestamp", OffsetDateTime.now().toString());
        return ResponseEntity.ok(payload);
    }

    @GetMapping("/identify/{identification}")
    @Override
    public ResponseEntity<StudentProfileDTO> identifyStudent(
            @PathVariable String identification) {

        return ResponseEntity.ok(
                studentService.getStudentProfile(identification)
        );
    }

    @GetMapping("/ranking")
    @Override
    public ResponseEntity<List<StudentRankingDTO>> getTopRanking() {
        return ResponseEntity.ok(studentService.getTopRanking());
    }
}