package com.choufjob.service.impl;

import com.choufjob.dto.chat.ChatMessageDto;
import com.choufjob.dto.chat.ChatRoomResponse;
import com.choufjob.model.ChatRoom;
import com.choufjob.model.Message;
import com.choufjob.repository.ChatRoomRepository;
import com.choufjob.repository.MessageRepository;
import com.choufjob.service.ChatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatServiceImpl implements ChatService {

    private final ChatRoomRepository chatRoomRepository;
    private final MessageRepository messageRepository;

    public ChatServiceImpl(ChatRoomRepository chatRoomRepository, MessageRepository messageRepository) {
        this.chatRoomRepository = chatRoomRepository;
        this.messageRepository = messageRepository;
    }

    @Override
    @Transactional
    public ChatRoomResponse createRoom(Long jobId, Long employerUserId, Long workerUserId) {
        ChatRoom room = chatRoomRepository.findByWorkerUserIdAndEmployerUserIdAndJob_Id(workerUserId, employerUserId, jobId)
                .orElseGet(() -> {
                    ChatRoom r = new ChatRoom();
                    r.setEmployerUserId(employerUserId);
                    r.setWorkerUserId(workerUserId);
                    return chatRoomRepository.save(r);
                });
        return new ChatRoomResponse(room.getId(), room.getWorkerUserId(), room.getEmployerUserId(), room.getJob() != null ? room.getJob().getId() : null);
    }

    @Override
    @Transactional
    public ChatMessageDto sendMessage(Long chatRoomId, String content) {
        ChatRoom room = chatRoomRepository.findById(chatRoomId).orElseThrow();
        Message message = new Message();
        message.setChatRoom(room);
        message.setContent(content);
        Message saved = messageRepository.save(message);
        return new ChatMessageDto(saved.getChatRoom().getId(), saved.getContent());
    }

    @Override
    public Page<ChatMessageDto> getMessages(Long chatRoomId, Pageable pageable) {
        ChatRoom room = chatRoomRepository.findById(chatRoomId).orElseThrow();
        return messageRepository.findByChatRoomOrderByCreatedAtDesc(room, pageable)
                .map(m -> new ChatMessageDto(m.getChatRoom().getId(), m.getContent()));
    }
}