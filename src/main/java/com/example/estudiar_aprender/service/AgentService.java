package com.example.estudiar_aprender.service;

import com.example.estudiar_aprender.DTO.*;
import com.example.estudiar_aprender.entity.Session;
import com.example.estudiar_aprender.entity.SessionMessage;
import com.example.estudiar_aprender.interfaces.LlmClient;
import com.example.estudiar_aprender.repository.SessionMessageRepository;
import com.example.estudiar_aprender.repository.SessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class AgentService {
    private final SessionRepository sessionRepository;
    private final SessionMessageRepository messageRepository;
    private final LlmClient llmClient;
    public String generateReply(String systemPrompt, String userPrompt){
        return "Ejecutando (mock). system=" + systemPrompt + " user=" + userPrompt;
    }

    @Transactional
    public SessionMessageResponse handleMessage(SessionMessageRequest req) {
        Session session = sessionRepository.findById(req.getSessionId())
                .orElseThrow(() -> new IllegalArgumentException("Session not found"));

        // 1) Guardar mensaje del estudiante
        messageRepository.save(SessionMessage.builder()
                .session(session)
                .sender("student")
                .content(req.getMessage())
                .meta(new HashMap<>())
                .build());

        // 2) Decidir rol/fase (router simple)
        var decision = decideRoleAndPhase(req.getMessage(), session);

        // 3) Construir prompt para el LLM (incluye contexto + últimas interacciones)
        String systemPrompt = buildSystemPrompt(session, decision.role, decision.phase);
        String userPrompt = buildUserPrompt(session, req.getMessage());

        // 4) Llamar al LLM
        String agentText = llmClient.generateReply(systemPrompt, userPrompt);

        // 5) Actualizar state
        StatePayload newState = session.getState();
        newState.setPhase(decision.phase);
        newState.setStepIndex((newState.getStepIndex() == null ? 0 : newState.getStepIndex()) + 1);
        // masteryEstimate: en MVP sube un poquito si fue EXPLICAR/GUIAR
        newState.setMasteryEstimate(Math.min(1.0, (newState.getMasteryEstimate() == null ? 0.2 : newState.getMasteryEstimate()) + 0.05));
        session.setState(newState);

        sessionRepository.save(session);

        // 6) Guardar mensaje del agente
        messageRepository.save(SessionMessage.builder()
                .session(session)
                .sender("agent")
                .roleSelected(decision.role)
                .phase(decision.phase)
                .content(agentText)
                .meta(new HashMap<>())
                .build());

        // 7) Responder
        return SessionMessageResponse.builder()
                .reply(AgentReply.builder()
                        .roleSelected(decision.role)
                        .phase(decision.phase)
                        .text(agentText)
                        .nextQuestion(extractNextQuestionFallback(agentText))
                        .build())
                .state(session.getState())
                .build();
    }

    private Decision decideRoleAndPhase(String msg, Session session) {
        String m = msg.toLowerCase();
        if (m.contains("quiz") || m.contains("pregunta") || m.contains("examen")) {
            return new Decision("evaluador", "EVALUAR");
        }
        if (m.contains("ayúdame") || m.contains("paso a paso") || m.contains("tarea") || m.contains("resolver")) {
            return new Decision("tutor", "GUIAR");
        }
        return new Decision("docente", "EXPLICAR");
    }

    private String buildSystemPrompt(Session session, String role, String phase) {
        ContextPayload c = session.getContext();
        return """
        Eres un agente universitario con tres roles: docente, tutor y evaluador.
        Contexto:
        - Carrera: %s
        - Curso: %s
        - Tema: %s
        - Nivel: %s
        - Objetivo: %s
        Rol activo: %s
        Fase: %s

        Reglas:
        - Si rol=tutor: guía con preguntas y pistas; no des solución completa.
        - Si rol=docente: explica claro con ejemplo aplicado a la carrera.
        - Si rol=evaluador: pregunta, evalúa y da retroalimentación formativa.
        """.formatted(c.getCareer(), c.getCourse(), c.getTopic(), c.getLevel(), c.getObjective(), role, phase);
    }

    private String buildUserPrompt(Session session, String studentMsg) {
        return "Mensaje del estudiante: " + studentMsg;
    }

    private String extractNextQuestionFallback(String agentText) {
        // MVP: opcional. Luego mejoramos para que el LLM devuelva JSON estructurado.
        return null;
    }

    private record Decision(String role, String phase) {}
}
