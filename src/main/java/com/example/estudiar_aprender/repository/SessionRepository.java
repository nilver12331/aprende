package com.example.estudiar_aprender.repository;

import com.example.estudiar_aprender.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SessionRepository  extends JpaRepository<Session, UUID> {

}
