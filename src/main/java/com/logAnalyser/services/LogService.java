package com.logAnalyser.services;

import com.logAnalyser.entities.Log;
import com.logAnalyser.repositories.LogRepository;
import com.logAnalyser.utils.HashUtil;
import com.logAnalyser.utils.LogNormalizer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;
    private final AiService aiService;

    public Log saveLog(Log log){

        String normalized= LogNormalizer.normalize(log.getMessage());
        String hash= HashUtil.generateHash(normalized);

        Optional<Log> existingLog=logRepository.findByErrorHash(hash);

        if (existingLog.isPresent()){
            Log existing=existingLog.get();
            existing.setOccurrenceCount(existing.getOccurrenceCount()+1);
            existing.setTimestamp(LocalDateTime.now());

            System.out.println("NORMALIZED: " + normalized);
            System.out.println("HASH: " + hash);
            return logRepository.save(existing);
        }
        else{
            Map<String, String> aiResult = aiService.analyzeLog(log.getMessage());

            log.setNormalizedMessage(normalized);
            log.setErrorHash(hash);
            log.setOccurrenceCount(1);
            log.setTimestamp(LocalDateTime.now());

            System.out.println("NORMALIZED: " + normalized);
            System.out.println("HASH: " + hash);

            log.setAiRootCause(aiResult.get("cause"));
            log.setAiSolution(aiResult.get("solution"));
            log.setSeverity(aiResult.get("severity"));
            return logRepository.save(log);
        }

    }
}
