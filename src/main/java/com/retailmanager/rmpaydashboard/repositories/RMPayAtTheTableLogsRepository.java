package com.retailmanager.rmpaydashboard.repositories;

import com.retailmanager.rmpaydashboard.models.rmpayAtTheTable.RMPayAtTheTable_Logs;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface RMPayAtTheTableLogsRepository extends CrudRepository<RMPayAtTheTable_Logs, Long> {

    List<RMPayAtTheTable_Logs> findAllByTerminal_TerminalIdOrderByCreatedAtDesc(Long terminalId);

    @Transactional
    void deleteAllByTerminal_TerminalId(Long terminalId);
}
