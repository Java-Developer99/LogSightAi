package com.logAnalyser.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Log {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;
    private String logLevel;

    @Column(length = 2000)
    private String message;

    @Column(length = 2000)
    private String normalizedMessage;

    @Column(unique = true)
    private String errorHash;

    private int occurrenceCount;

    private LocalDateTime timestamp;

    @Column(length = 2000)
    private String aiRootCause;

    @Column(length = 2000)
    private String aiSolution;

    private String severity; // LOW, MEDIUM, HIGH
}
