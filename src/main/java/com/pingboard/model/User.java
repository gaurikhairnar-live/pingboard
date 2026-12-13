
package com.pingboard.model;

import java.time.LocalDateTime;

public record User(
        long id,
        String email,
        String passwordHash,
        String name,
        LocalDateTime createdAt) {
}
