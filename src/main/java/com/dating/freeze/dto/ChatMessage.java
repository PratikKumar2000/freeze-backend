package com.dating.freeze.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    private MessageType type;
    private String content;
    private String sender;
    private String recipient;
    private String timestamp;

    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE,
        PRIVATE
    }
}
