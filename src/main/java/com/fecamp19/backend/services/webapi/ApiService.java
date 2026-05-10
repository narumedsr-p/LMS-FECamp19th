package com.fecamp19.backend.services.webapi;

import com.fecamp19.backend.dtos.line.request.LineNotifyRequestDTO;
import com.fecamp19.backend.dtos.line.response.LineNotifyResponseDTO;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.iam.Camper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Objects;

@Service
public class ApiService {
    private final WebClient webClient;

    public ApiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("https://bb40-2001-44c8-411a-80bf-f97d-e652-4992-e78f.ngrok-free.app").build();
    }

    public Mono<LineNotifyResponseDTO> postLineNotify(Announcement announcement) {
        Classroom classroom = announcement.getClassroom();
        Baan baan = classroom.getBaan();

        List<String> userLineIds = baan.getCampers().stream()
                .map(Camper::getIdLine)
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
