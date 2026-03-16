package com.ecopoint.controller;

import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;
import com.ecopoint.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/identify/{identification}")
    public ResponseEntity<StudentProfileDTO> identifyStudent(
            @PathVariable String identification) {

        return ResponseEntity.ok(
                studentService.getStudentProfile(identification)
        );
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<StudentRankingDTO>> getTopRanking() {
        return ResponseEntity.ok(studentService.getTopRanking());
    }
}