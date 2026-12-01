package com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RMPayAtTheTable_LogsResponseDTO {
    private Long id;
    private String level;
    private String tag;
    private String message;
    private String stacktrace;
    private String serial;
    /** Fecha del log en el equipo. */
    private Instant deviceCreatedAt;
    /** Fecha en que llego al servidor. */
    private Instant createdAt;
}
