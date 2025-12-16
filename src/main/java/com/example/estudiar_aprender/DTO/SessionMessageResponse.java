package com.example.estudiar_aprender.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SessionMessageResponse {
    private AgentReply reply;
    private StatePayload state;
}
