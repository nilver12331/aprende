package com.example.estudiar_aprender.controller;

import com.example.estudiar_aprender.DTO.SessionMessageRequest;
import com.example.estudiar_aprender.DTO.SessionMessageResponse;
import com.example.estudiar_aprender.DTO.StartSessionRequest;
import com.example.estudiar_aprender.DTO.StartSessionResponse;
import com.example.estudiar_aprender.service.AgentService;
import com.example.estudiar_aprender.service.SessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/session")
public class SessionController {
    private final SessionService sessionService;
    private final AgentService agentService;
    public  SessionController(SessionService sessionService,AgentService agentService ){
        this.sessionService=sessionService;
        this.agentService= agentService;
    }
    @PostMapping("/start")
    public ResponseEntity<StartSessionResponse> start(@RequestBody StartSessionRequest req) {
        return ResponseEntity.ok(sessionService.startSession(req));
    }
    @PostMapping("/message")
    public ResponseEntity<SessionMessageResponse> message(@RequestBody SessionMessageRequest req) {
        return ResponseEntity.ok(agentService.handleMessage(req));
    }
}
