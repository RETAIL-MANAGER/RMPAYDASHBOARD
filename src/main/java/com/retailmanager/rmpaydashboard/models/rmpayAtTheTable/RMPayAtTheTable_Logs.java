package com.retailmanager.rmpaydashboard.models.rmpayAtTheTable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

/**
 * Logs enviados desde RMpay Lite (@Table). Van asociados al terminal de RMpay@Table,
 * no al terminal de RMpay normal (ver models.Logs).
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class RMPayAtTheTable_Logs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = true, columnDefinition = "varchar(MAX)")
    private String level;

    @Column(nullable = true, columnDefinition = "varchar(MAX)")
    private String tag;

    @Column(nullable = true, columnDefinition = "varchar(MAX)")
    private String message;

    @Column(nullable = true, columnDefinition = "varchar(MAX)")
    private String stacktrace;

    @Column(nullable = true)
    private String serial;

    /** Momento en que se genero el log en el equipo (si el equipo lo envia). */
    @Column(nullable = true)
    private Instant deviceCreatedAt;

    /** Momento en que el servidor recibio el log. */
    @Column(updatable = false)
    private Instant createdAt;

    @ManyToOne(optional = false)
    @JoinColumn(name = "terminalId")
    private RMPayAtTheTable_Terminal terminal;

    @PrePersist
    private void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = Instant.now();
        }
    }
}
