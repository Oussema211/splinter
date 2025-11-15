package com.choufjob.dto.chat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ChatMessageDto {
    @NotNull
    private Long chatRoomId;
    @NotBlank
    private String content;

    public ChatMessageDto() {}
    public ChatMessageDto(Long chatRoomId, String content) {
        this.chatRoomId = chatRoomId;
        this.content = content;
    }

    public Long getChatRoomId() { return chatRoomId; }
    public void setChatRoomId(Long chatRoomId) { this.chatRoomId = chatRoomId; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}