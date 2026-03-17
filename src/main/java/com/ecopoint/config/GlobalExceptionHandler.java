package com.ecopoint.config;

import com.ecopoint.entity.dto.DepositCooldownResponseDTO;
import com.ecopoint.exception.DepositCooldownException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(DepositCooldownException.class)
    public ResponseEntity<DepositCooldownResponseDTO> handleDepositCooldownException(
            DepositCooldownException ex) {
        log.error("Excepcion de cooldown de deposito: {} (remainingSeconds={})",
                ex.getMessage(), ex.getRemainingSeconds(), ex);

        DepositCooldownResponseDTO response = DepositCooldownResponseDTO.builder()
                .message(ex.getMessage())
                .remainingSeconds(ex.getRemainingSeconds())
                .build();

        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException ex) {
        log.error("Excepcion de argumento invalido: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(java.util.Collections.singletonMap("message", ex.getMessage()));
    }
}
