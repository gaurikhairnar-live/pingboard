
package com.pingboard.model;

import java.time.LocalDateTime;

public record Monitor(
        long id,
        long userId,
        String name,
        String url,
        int checkIntervalSec,
        int timeoutMs,
        int expectedStatus,
        boolean active,
        String currentStatus,
        LocalDateTime createdAt) {
}
