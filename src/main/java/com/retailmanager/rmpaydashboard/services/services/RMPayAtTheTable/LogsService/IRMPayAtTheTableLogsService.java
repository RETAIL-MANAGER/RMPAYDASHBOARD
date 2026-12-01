package com.retailmanager.rmpaydashboard.services.services.RMPayAtTheTable.LogsService;

import com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable.RMPayAtTheTable_LogsDTO;
import com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable.RMPayAtTheTable_LogsResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IRMPayAtTheTableLogsService {

    /** Guarda los logs enviados por RMpay Lite; cada uno se asocia al terminal por serialNumber. */
    ResponseEntity<?> add(List<RMPayAtTheTable_LogsDTO> logs);

    ResponseEntity<List<RMPayAtTheTable_LogsResponseDTO>> getAllByTerminalId(Long terminalId);

    ResponseEntity<?> removeAllByTerminalId(Long terminalId);
}
