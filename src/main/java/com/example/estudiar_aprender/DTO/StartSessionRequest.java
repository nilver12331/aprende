package com.example.estudiar_aprender.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StartSessionRequest {
    private String studentId;
    private ContextPayload context;
}
