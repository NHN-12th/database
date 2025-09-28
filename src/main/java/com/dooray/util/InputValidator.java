package com.dooray.util;

import java.time.LocalDateTime;

public class InputValidator {
    public static void requirePositive(int value, String field) {
        if (value <= 0) throw new IllegalArgumentException(field + " must be positive");
    }

    public static void requireNonNull(Object o, String field) {
        if (o == null) throw new IllegalArgumentException(field + " must not be null");
    }

    public static void requireStartBeforeEnd(LocalDateTime start, LocalDateTime end) {
        if (end.isBefore(start)) throw new IllegalArgumentException("ended_at must be >= started_at");
    }

    public static void requireResult(String result) {
        if (!("WIN".equals(result) || "LOSE".equals(result))) {
            throw new IllegalArgumentException("result must be WIN or LOSE");
        }
    }
}