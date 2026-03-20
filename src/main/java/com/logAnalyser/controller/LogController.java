package com.logAnalyser.controller;

import com.logAnalyser.LogDto;
import com.logAnalyser.entities.Log;
import com.logAnalyser.services.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/logs")
public class LogController {

    private final LogService logService;

    @PostMapping("/save")
    public ResponseEntity<?> saveLog(@RequestBody LogDto request) {

        Log log = new Log();
        log.setServiceName(request.getServiceName());
        log.setLogLevel(request.getLogLevel());
        log.setMessage(request.getMessage());

        return ResponseEntity.ok(logService.saveLog(log));
    }
}
