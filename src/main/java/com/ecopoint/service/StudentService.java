package com.ecopoint.service;

import com.ecopoint.entity.dto.StudentProfileDTO;
import com.ecopoint.entity.dto.StudentRankingDTO;

import java.util.List;

public interface StudentService {
    StudentProfileDTO getStudentProfile(String identification);
    List<StudentRankingDTO> getTopRanking();
}