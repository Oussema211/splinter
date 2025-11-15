package com.choufjob.repository;

import com.choufjob.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    Optional<ChatRoom> findByWorkerUserIdAndEmployerUserIdAndJob_Id(Long workerUserId, Long employerUserId, Long jobId);
}