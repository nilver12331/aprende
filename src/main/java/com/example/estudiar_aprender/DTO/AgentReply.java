package com.example.estudiar_aprender.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AgentReply {
    private String roleSelected;
    private String phase;
    private String text;
    private String nextQuestion;
}
