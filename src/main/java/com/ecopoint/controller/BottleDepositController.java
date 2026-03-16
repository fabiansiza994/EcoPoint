package com.ecopoint.controller;

import com.ecopoint.controller.api.BottleDepositApi;
import com.ecopoint.entity.dto.BottleDepositRequestDTO;
import com.ecopoint.entity.dto.BottleDepositResponseDTO;
import com.ecopoint.service.BottleDepositService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/deposits")
@RequiredArgsConstructor
public class BottleDepositController implements BottleDepositApi {
    private final BottleDepositService bottleDepositService;

    @GetMapping("/status")
    @Override
    public ResponseEntity<Map<String, Object>> status() {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("service", "deposits");
        payload.put("status", "UP");
        payload.put("timestamp", OffsetDateTime.now().toString());
        return ResponseEntity.ok(payload);
    }

    @PostMapping
    @Override
    public ResponseEntity<BottleDepositResponseDTO> registerDeposit(
            @RequestBody @Valid BottleDepositRequestDTO requestDTO) {

        BottleDepositResponseDTO response = bottleDepositService.registerDeposit(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
