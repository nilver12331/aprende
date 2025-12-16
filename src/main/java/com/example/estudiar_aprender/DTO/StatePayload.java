package com.example.estudiar_aprender.DTO;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StatePayload {
    private String phase;          // "DIAGNOSTICAR", "EXPLICAR", etc.
    private Integer stepIndex;     // 0,1,2...
    private Integer attemptsLeft;  // 3,2,1...
    private Double masteryEstimate;
}
