package com.choufjob.service;

import com.choufjob.dto.chat.ChatMessageDto;
import com.choufjob.dto.chat.ChatRoomResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ChatService {
    ChatRoomResponse createRoom(Long jobId, Long employerUserId, Long workerUserId);
    ChatMessageDto sendMessage(Long chatRoomId, String content);
    Page<ChatMessageDto> getMessages(Long chatRoomId, Pageable pageable);
}