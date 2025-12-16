package com.example.estudiar_aprender.repository;

import com.example.estudiar_aprender.DTO.SessionMessageRequest;
import com.example.estudiar_aprender.DTO.SessionMessageResponse;
import com.example.estudiar_aprender.entity.SessionMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SessionMessageRepository extends JpaRepository<SessionMessage, UUID> {
    List<SessionMessageRequest> findTop20BySession_IdOrderByCreatedAtDesc(UUID sessionId);
}
