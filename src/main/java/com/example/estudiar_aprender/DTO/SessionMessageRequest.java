package com.example.estudiar_aprender.DTO;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionMessageRequest {
    private UUID sessionId;
    private String message;
}
