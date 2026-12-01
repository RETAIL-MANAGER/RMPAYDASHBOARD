package com.retailmanager.rmpaydashboard.services.services.RMPayAtTheTable.LogsService;

import com.retailmanager.rmpaydashboard.exceptionControllers.exceptions.EntidadNoExisteException;
import com.retailmanager.rmpaydashboard.models.rmpayAtTheTable.RMPayAtTheTable_Logs;
import com.retailmanager.rmpaydashboard.models.rmpayAtTheTable.RMPayAtTheTable_Terminal;
import com.retailmanager.rmpaydashboard.repositories.RMPayAtTheTableLogsRepository;
import com.retailmanager.rmpaydashboard.repositories.TerminalPayAtTableRepository;
import com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable.RMPayAtTheTable_LogsDTO;
import com.retailmanager.rmpaydashboard.services.DTO.RMPayAtTheTable.RMPayAtTheTable_LogsResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RMPayAtTheTableLogsService implements IRMPayAtTheTableLogsService {

    private final RMPayAtTheTableLogsRepository logsRepository;
    private final TerminalPayAtTableRepository terminalRepository;

    @Override
    public ResponseEntity<?> add(List<RMPayAtTheTable_LogsDTO> logsDTOList) {
        if (logsDTOList == null || logsDTOList.isEmpty()) {
            return new ResponseEntity<>("La lista de logs está vacía", HttpStatus.BAD_REQUEST);
        }

        // Cache de terminales por serial para no consultar una vez por log
        Map<String, Optional<RMPayAtTheTable_Terminal>> terminals = new HashMap<>();
        List<RMPayAtTheTable_Logs> toSave = new ArrayList<>();

        for (RMPayAtTheTable_LogsDTO dto : logsDTOList) {
            if (dto == null || dto.getSerialNumber() == null || dto.getSerialNumber().isBlank()) {
                continue;
            }
            Optional<RMPayAtTheTable_Terminal> terminal = terminals.computeIfAbsent(
                    dto.getSerialNumber(), terminalRepository::findBySerialNumber);
            if (terminal.isEmpty()) {
                continue;
            }

            RMPayAtTheTable_Logs log = new RMPayAtTheTable_Logs();
            log.setLevel(dto.getLevel());
            log.setTag(dto.getTag());
            log.setMessage(dto.getMessage());
            log.setStacktrace(dto.getStacktrace());
            log.setSerial(dto.getSerialNumber());
            log.setDeviceCreatedAt(dto.getCreatedAt());
            log.setTerminal(terminal.get());
            toSave.add(log);
        }

        if (toSave.isEmpty()) {
            return new ResponseEntity<>(
                    "Ningún log tiene un terminal registrado con ese serial",
                    HttpStatus.BAD_REQUEST);
        }

        logsRepository.saveAll(toSave);
        return new ResponseEntity<>(true, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<RMPayAtTheTable_LogsResponseDTO>> getAllByTerminalId(Long terminalId) {
        if (!terminalRepository.existsById(terminalId)) {
            throw new EntidadNoExisteException(
                    "El terminal con ID " + terminalId + " no existe en la Base de datos");
        }

        List<RMPayAtTheTable_LogsResponseDTO> response = logsRepository
                .findAllByTerminal_TerminalIdOrderByCreatedAtDesc(terminalId)
                .stream()
                .map(log -> new RMPayAtTheTable_LogsResponseDTO(
                        log.getId(),
                        log.getLevel(),
                        log.getTag(),
                        log.getMessage(),
                        log.getStacktrace(),
                        log.getSerial(),
                        log.getDeviceCreatedAt(),
                        log.getCreatedAt()))
                .toList();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<?> removeAllByTerminalId(Long terminalId) {
        if (!terminalRepository.existsById(terminalId)) {
            throw new EntidadNoExisteException(
                    "El terminal con ID " + terminalId + " no existe en la Base de datos");
        }
        logsRepository.deleteAllByTerminal_TerminalId(terminalId);
        return ResponseEntity.ok(true);
    }
}
