package com.example.estudiar_aprender.interfaces;

public interface LlmClient {
    String generateReply(String systemPrompt, String userPrompt);
}
