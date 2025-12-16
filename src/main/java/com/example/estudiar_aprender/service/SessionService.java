package com.example.estudiar_aprender.service;

import com.example.estudiar_aprender.DTO.StartSessionRequest;
import com.example.estudiar_aprender.DTO.StartSessionResponse;
import com.example.estudiar_aprender.DTO.StatePayload;
import com.example.estudiar_aprender.entity.Session;
import com.example.estudiar_aprender.repository.SessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    public SessionService(SessionRepository sessionRepository) {
        this.sessionRepository = sessionRepository;
    }
    public StartSessionResponse startSession(StartSessionRequest req) {
        int attempts = (req.getContext().getAttemptsPerTask() != null)
                ? req.getContext().getAttemptsPerTask()
                : 3;

        StatePayload initialState = StatePayload.builder()
                .phase("DIAGNOSTICAR")
                .stepIndex(0)
                .attemptsLeft(attempts)
                .masteryEstimate(0.2)
                .build();

        Session session = Session.builder()
                .studentId(req.getStudentId())
                .context(req.getContext())
                .state(initialState)
                .active(true)
                .build();

        Session saved = sessionRepository.save(session);

        return StartSessionResponse.builder()
                .sessionId(saved.getId())
                .state(saved.getState())
                .build();
    }
}
