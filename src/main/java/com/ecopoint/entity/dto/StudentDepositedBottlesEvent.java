package com.ecopoint.entity.dto;

import com.ecopoint.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class StudentDepositedBottlesEvent {
    private Student student;
    private Integer bottleCount;
}
