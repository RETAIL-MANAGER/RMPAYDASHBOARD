package com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * Log enviado por RMpay Lite. El terminal se identifica por serialNumber.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RMPayAtTheTable_LogsDTO {
    private String level;
    private String tag;
    private String message;
    private String stacktrace;
    private String serialNumber;
    /** Fecha del log en el equipo (opcional). */
    private Instant createdAt;
}
