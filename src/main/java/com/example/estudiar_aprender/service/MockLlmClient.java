package com.example.estudiar_aprender.service;

import com.example.estudiar_aprender.interfaces.LlmClient;
import org.springframework.stereotype.Service;

@Service

public class MockLlmClient implements LlmClient {
    @Override
    public String generateReply(String systemPrompt, String userPrompt) {
        return "Ejecutando";
    }
}
