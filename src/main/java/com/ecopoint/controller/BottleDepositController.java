package com.ecopoint.controller;

import com.ecopoint.entity.dto.BottleDepositRequestDTO;
import com.ecopoint.entity.dto.BottleDepositResponseDTO;
import com.ecopoint.service.BottleDepositService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class BottleDepositController {
    private final BottleDepositService bottleDepositService;

    @PostMapping
    public ResponseEntity<BottleDepositResponseDTO> registerDeposit(
            @RequestBody @Valid BottleDepositRequestDTO requestDTO) {

        BottleDepositResponseDTO response = bottleDepositService.registerDeposit(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
