package com.fecamp19.backend.dtos.line.request;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.OffsetDateTime;
import java.util.List;

public record LineNotifyRequestDTO(
    String type,                 // "AN" or "QA"
    Announce announce,           // null if type = "QA"
    Board board,                 // null if type = "AN"
    Conversation conversation    // null if type = "AN" or board is new and not replied yet
) {

    public record Announce(
        String topic,
        String classroom,
        List<String> userLineId,
        String message,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
        OffsetDateTime createAt // ISO 8601
    ) {}

    public record Board(
        String topic,
        String ownerLineId,
        String ownerName,
        String subject,
        String description,
        Participant participant
    ) {}

    public record Participant(
        List<String> staffParticipant,
        List<String> camperParticipant
    ) {}

    public record Conversation(
        ReplyingConversationOwner replyingConversationOwner,
        String replyingConversationMessage,
        RepliedConversationOwner repliedConversationOwner
    ) {}

    public record ReplyingConversationOwner(
        String replyingConversationLineUserId,
        String replyingConversationRole
    ) {}

    public record RepliedConversationOwner(
        String repliedConversationLineUserId,
        String repliedConversationRole
    ) {}
}
