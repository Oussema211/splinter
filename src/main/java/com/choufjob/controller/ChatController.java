package com.choufjob.controller;

import com.choufjob.dto.chat.ChatMessageDto;
import com.choufjob.dto.chat.ChatRoomResponse;
import com.choufjob.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(ChatService chatService, SimpMessagingTemplate messagingTemplate) {
        this.chatService = chatService;
        this.messagingTemplate = messagingTemplate;
    }

    @PostMapping("/rooms")
    public ResponseEntity<ChatRoomResponse> createRoom(@RequestParam Long jobId,
                                                       @RequestParam Long employerUserId,
                                                       @RequestParam Long workerUserId) {
        return ResponseEntity.ok(chatService.createRoom(jobId, employerUserId, workerUserId));
    }

    @GetMapping("/rooms/{roomId}/messages")
    public ResponseEntity<Page<ChatMessageDto>> getMessages(@PathVariable Long roomId,
                                                            @RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(chatService.getMessages(roomId, PageRequest.of(page, size)));
    }

    @MessageMapping("/chat/send")
    public void receiveMessage(@Payload @Valid ChatMessageDto message) {
        ChatMessageDto saved = chatService.sendMessage(message.getChatRoomId(), message.getContent());
        messagingTemplate.convertAndSend("/topic/chat/" + saved.getChatRoomId(), saved);
    }
}