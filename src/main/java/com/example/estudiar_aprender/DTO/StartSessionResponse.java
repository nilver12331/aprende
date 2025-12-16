package com.example.estudiar_aprender.DTO;

import lombok.*;

import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StartSessionResponse {
    private UUID sessionId;
    private StatePayload state;
}
