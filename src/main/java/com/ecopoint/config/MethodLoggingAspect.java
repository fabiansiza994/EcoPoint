package com.ecopoint.config;

import lombok.extern.slf4j.Slf4j;
import java.util.function.Supplier;

@Slf4j
public class MethodLoggingAspect {

    private MethodLoggingAspect() {
    }

    public static <T> T logExecution(String methodName, Supplier<T> action) {
        long startNanos = System.nanoTime();
        log.info("Inicio {}", methodName);
        try {
            T result = action.get();
            long elapsedMs = (System.nanoTime() - startNanos) / 1_000_000;
            log.info("Fin {} en {} ms", methodName, elapsedMs);
            return result;
        } catch (Exception ex) {
            long elapsedMs = (System.nanoTime() - startNanos) / 1_000_000;
            log.error("Error {} en {} ms: {}", methodName, elapsedMs, ex.getMessage(), ex);
            throw ex;
        }
    }
}


