package com.logAnalyser.services;

import com.logAnalyser.entities.Log;
import com.logAnalyser.repositories.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;

    public Log saveLog(Log log){
        log.setTimestamp(LocalDateTime.now());
        return logRepository.save(log);
    }
}
