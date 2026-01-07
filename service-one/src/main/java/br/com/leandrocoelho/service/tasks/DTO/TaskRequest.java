package br.com.leandrocoelho.service.tasks.DTO;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record TaskRequest(
        String title,
        String email,
        LocalDateTime dueDate,
        Boolean notified
) {
}
