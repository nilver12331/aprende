package com.example.estudiar_aprender.DTO;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContextPayload {
    private String career;
    private String course;
    private String topic;
    private String level;
    private String objective;
    private List<String> roles;          // ["docente","tutor","evaluador"]
    private Integer attemptsPerTask;
}
