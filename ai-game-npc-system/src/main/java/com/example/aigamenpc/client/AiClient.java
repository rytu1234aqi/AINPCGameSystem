package com.example.aigamenpc.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiClient {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${deepseek.api-key}")
    private String apiKey;

    @Value("${deepseek.api-url}")
    private String apiUrl;

    @Value("${deepseek.model}")
    private String model;

    public String chat(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> systemMessage = new HashMap<>();
        systemMessage.put("role", "system");
        systemMessage.put("content", "你是一个游戏剧情策划助手。请严格按照用户要求输出内容，生成 JSON 时不要输出解释文字。");

        Map<String, Object> userMessage = new HashMap<>();
        userMessage.put("role", "user");
        userMessage.put("content", prompt);

        Map<String, Object> thinking = new HashMap<>();
        thinking.put("type", "enabled");

        Map<String, Object> body = new HashMap<>();
        body.put("model", model);
        body.put("messages", List.of(systemMessage, userMessage));
        body.put("thinking", thinking);
        body.put("reasoning_effort", "high");
        body.put("stream", false);
        body.put("temperature", 0.7);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);
        Map result = response.getBody();
        if (result == null || !result.containsKey("choices")) {
            throw new RuntimeException("DeepSeek API 返回结果为空或格式错误");
        }

        List choices = (List) result.get("choices");
        if (choices == null || choices.isEmpty()) {
            throw new RuntimeException("DeepSeek API 未返回可用结果");
        }

        Map firstChoice = (Map) choices.get(0);
        Map messageMap = (Map) firstChoice.get("message");
        if (messageMap == null || !messageMap.containsKey("content")) {
            throw new RuntimeException("DeepSeek API 返回 message.content 为空");
        }

        return (String) messageMap.get("content");
    }
}
