package com.logAnalyser.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class AiService {

    private final WebClient webClient;

    private final ObjectMapper objectMapper;

    @Value("${openai.api.key}")
    private String API_KEY;

//    public Map<String, String> analyzeLog(String logMessage) {
//
//        String prompt = """
//    You are a backend error analysis system.
//
//    Return ONLY valid JSON. No explanation.
//
//    Format:
//    {
//      "cause": "...",
//      "solution": "...",
//      "severity": "LOW|MEDIUM|HIGH"
//    }
//
//    Log:
//    %s
//    """.formatted(logMessage);
//
//        try {
//            Map<String, Object> response = webClient.post()
//                    .uri("https://api.openai.com/v1/chat/completions")
//                    .header("Authorization", "Bearer " + API_KEY)
//                    .header("Content-Type", "application/json")
//                    .bodyValue(Map.of(
//                            "model", "gpt-4o-mini",
//                            "messages", List.of(
//                                    Map.of("role", "user", "content", prompt)
//                            )
//                    ))
//                    .retrieve()
//                    .bodyToMono(Map.class)
//                    .block();
//
//            System.out.println("RAW AI RESPONSE: " + response);
//            List<Map<String, Object>> choices =
//                    (List<Map<String, Object>>) response.get("choices");
//
//            Map<String, Object> message =
//                    (Map<String, Object>) choices.get(0).get("message");
//
//            String content = (String) message.get("content");
//
//
//            // 🔥 CLEAN + EXTRACT JSON
//            content = content.replaceAll("```json", "")
//                    .replaceAll("```", "")
//                    .trim();
//
//            int start = content.indexOf("{");
//            int end = content.lastIndexOf("}");
//
//            if (start != -1 && end != -1) {
//                content = content.substring(start, end + 1);
//            } else {
//                throw new RuntimeException("Invalid AI response");
//            }
//
//            return objectMapper.readValue(
//                    content,
//                    new TypeReference<Map<String, String>>() {}
//            );
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            Map<String, String> fallback = new HashMap<>();
//            fallback.put("cause", "AI parsing failed");
//            fallback.put("solution", "Check logs manually");
//            fallback.put("severity", "MEDIUM");
//
//            return fallback;
//        }
//    }

    public Map<String, String> analyzeLog(String logMessage) {

        String prompt = """
    Return ONLY JSON:
    {
      "cause": "...",
      "solution": "...",
      "severity": "LOW|MEDIUM|HIGH"
    }

    Log: %s
    """.formatted(logMessage);

        try {
            Map response = webClient.post()
                    .uri("https://generativelanguage.googleapis.com/v1/models/gemini-pro:generateContent?key=" + API_KEY)
                    .bodyValue(Map.of(
                            "contents", List.of(
                                    Map.of("parts", List.of(
                                            Map.of("text", prompt)
                                    ))
                            )
                    ))
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            System.out.println("GEMINI RESPONSE: " + response);

            List candidates = (List) response.get("candidates");
            Map content = (Map) ((Map) candidates.get(0)).get("content");
            List parts = (List) content.get("parts");

            String text = (String) ((Map) parts.get(0)).get("text");

            text = text.replaceAll("```json", "")
                    .replaceAll("```", "")
                    .trim();

            return objectMapper.readValue(text, Map.class);

        } catch (Exception e) {
            e.printStackTrace();

            Map<String, String> fallback = new HashMap<>();
            fallback.put("cause", "AI failed");
            fallback.put("solution", "Check manually");
            fallback.put("severity", "MEDIUM");
            return fallback;
        }
    }
}