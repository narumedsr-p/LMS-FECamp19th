package com.fecamp19.backend.services.webapi;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.line.request.LineNotifyRequestDTO;
import com.fecamp19.backend.dtos.line.response.LineNotifyResponseDTO;
import com.fecamp19.backend.enums.ROLE;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.iam.UserRole;
import com.fecamp19.backend.models.interaction.Board;
import com.fecamp19.backend.models.interaction.Conversation;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.ConversationRepository;

import reactor.core.publisher.Mono;

@Service
public class ApiService {
    private final WebClient webClient;
    
    @Autowired
    private ConversationRepository conversationRepository;
    @Autowired
    private UserRepository userRepository;

    public ApiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://fecamp-lineoa.onrender.com").build();
    }

    public Mono<LineNotifyResponseDTO> postLineNotify(Board board, Long userId) {
        List<Conversation> conversations = conversationRepository.findByBoardId(board.getId(), Sort.by("createdAt").descending());

        User boardOwner = board.getCreator();
        String ownerLineId = boardOwner.getCamper() == null ?
            boardOwner.getStaff().getLineUserId() :
            boardOwner.getCamper().getLineUserId();
        String ownerName = boardOwner.getCamper() == null ?
            boardOwner.getStaff().getName() :
            boardOwner.getCamper().getName();
        
        User replyUser = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        String replyUserLineId = replyUser.getCamper() == null ?
            replyUser.getStaff().getLineUserId() :
            replyUser.getCamper().getLineUserId();

        Set<String> camperSet = new HashSet<>();
        Set<String> staffSet = new HashSet<>();
        Conversation latestConv = null;
        Conversation repliedConv = null;

        if (conversations.isEmpty()) {
            staffSet.addAll(userRepository.findStaffLineIdsByRole(ROLE.VCK, userId));
        } else {
            for (Conversation c : conversations) {
                if (latestConv == null) {
                    latestConv = c;
                } else if (!c.getUser().getId().equals(latestConv.getUser().getId())){
                    repliedConv = c;
                    if (c.getUser().getCamper() != null) {
                        camperSet.add(c.getUser().getCamper().getLineUserId());
                    } else {
                        staffSet.add(c.getUser().getStaff().getLineUserId());
                    }
                    break;
                }
            }
            if (!board.getCreator().getId().equals(userId)) {
                if (board.getCreator().getCamper() != null) {
                    camperSet.add(board.getCreator().getCamper().getLineUserId());
                } else {
                    staffSet.add(board.getCreator().getStaff().getLineUserId());
                }
            }
        }

        List<String> camperLineIds = new ArrayList<>(camperSet);
        List<String> staffLineIds = new ArrayList<>(staffSet);

        LineNotifyRequestDTO request = new LineNotifyRequestDTO(
            "QA",
            null,
            new LineNotifyRequestDTO.Board(
                board.getTopic(),
                ownerLineId,
                ownerName,
                board.getSubject().toString(),
                board.getDescription(),
                new LineNotifyRequestDTO.Participant(
                    staffLineIds,
                    camperLineIds
                )
            ),
            latestConv == null ? null : (
                new LineNotifyRequestDTO.Conversation(
                    new LineNotifyRequestDTO.ReplyingConversationOwner(
                        replyUserLineId,
                        replyUser.getStaff() == null ? "camper" : "staff"
                    ),
                    latestConv.getMessage(),
                    repliedConv == null ? null : new LineNotifyRequestDTO.RepliedConversationOwner(
                        repliedConv.getUser().getCamper() == null ?
                            repliedConv.getUser().getStaff().getLineUserId() :
                            repliedConv.getUser().getCamper().getLineUserId(),
                        repliedConv.getUser().getCamper() == null ? "staff" : "camper"
                    )
                )
            )
        );
        return webClient.post()
            .uri("/api/line/notify")
            .bodyValue(request)
            .retrieve()
            .bodyToMono(LineNotifyResponseDTO.class);
    }

    public Mono<LineNotifyResponseDTO> postLineNotify(Announcement announcement) {
        Classroom classroom = announcement.getClassroom();
        Baan baan = classroom.getBaan();

        List<String> userLineIds = baan.getCampers().stream()
                .map(Camper::getLineUserId)
                .filter(Objects::nonNull)
                .toList();

        OffsetDateTime createdAt = announcement.getCreatedAt()
                .atOffset(ZoneOffset.ofHours(7));

        LineNotifyRequestDTO request = new LineNotifyRequestDTO(
                "AN",
                new LineNotifyRequestDTO.Announce(
                        announcement.getTopic(),
                        classroom.getSubject().toString(),
                        userLineIds,
                        announcement.getMessage(),
                        createdAt
                ),
                null,
                null
        );

        return webClient.post()
                .uri("/api/line/notify")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LineNotifyResponseDTO.class);
    }
}
