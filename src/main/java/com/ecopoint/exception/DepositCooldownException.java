package com.ecopoint.exception;

import lombok.Getter;

@Getter
public class DepositCooldownException extends RuntimeException {

    private final long remainingSeconds;

    public DepositCooldownException(String message, long remainingSeconds) {
        super(message);
        this.remainingSeconds = remainingSeconds;
    }
}