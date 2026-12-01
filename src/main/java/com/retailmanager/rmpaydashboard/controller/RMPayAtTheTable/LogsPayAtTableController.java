package com.retailmanager.rmpaydashboard.controller.RMPayAtTheTable;

import com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable.RMPayAtTheTable_LogsDTO;
import com.retailmanager.rmpaydashboard.services.services.RMPayAtTheTable.LogsService.IRMPayAtTheTableLogsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Logs de RMpay Lite (@Table). POST lo usa la app; GET y DELETE solo el panel admin
 * (ver WebSecurityConfig).
 */
@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/api/payAtTheTable/logs")
public class LogsPayAtTableController {

    private final IRMPayAtTheTableLogsService logsService;

    @PostMapping("/list")
    public ResponseEntity<?> addList(@RequestBody List<RMPayAtTheTable_LogsDTO> logs) {
        return logsService.add(logs);
    }

    @GetMapping("/terminal/{terminalId}")
    public ResponseEntity<?> getAllByTerminalId(@PathVariable Long terminalId) {
        return logsService.getAllByTerminalId(terminalId);
    }

    @DeleteMapping("/terminal/{terminalId}")
    public ResponseEntity<?> removeAllByTerminalId(@PathVariable Long terminalId) {
        return logsService.removeAllByTerminalId(terminalId);
    }
}
