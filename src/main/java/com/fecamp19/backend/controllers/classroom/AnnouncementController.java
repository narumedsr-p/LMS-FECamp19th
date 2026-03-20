package com.fecamp19.backend.controllers.classroom;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.fecamp19.backend.dtos.classroom.ClassroomDTOMapper;
import com.fecamp19.backend.models.classroom.Announcement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.classroom.request.CreateAnnouncementRequestDTO;
import com.fecamp19.backend.dtos.classroom.request.DeleteAnnouncementRequestDTO;
import com.fecamp19.backend.dtos.ApiResponse;
import com.fecamp19.backend.dtos.classroom.response.AnnouncementResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.services.classroom.AnnouncementService;


@RestController
@RequestMapping("api/v1")
public class AnnouncementController {
    @Autowired
    private AnnouncementService announcementService;

    // 2.11. Get Announcements
    // GET /api/v1/announcements
    @GetMapping("/announcements")
    public ResponseEntity<ApiResponse<List<AnnouncementResponseDTO>>> getAnnouncements(
        @RequestParam(required = false) String baan,
        @RequestParam(required = false) SUBJECT subject,
        @RequestParam(defaultValue = "desc") String sortByOrder,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int limit
    ) {
        Page<Announcement> announcementPage = announcementService.findAnnouncement(baan, subject, page - 1, limit, sortByOrder);
        return ResponseEntity.ok(ApiResponse.<List<AnnouncementResponseDTO>>builder()
            .status("success")
            .data(ClassroomDTOMapper.toAnnouncementResponseList(announcementPage.getContent()))
            .meta(Map.of(
                "totalItems", announcementPage.getTotalElements(),
                "limit", announcementPage.getSize(),
                "totalPages", announcementPage.getTotalPages(),
                "currentPage", announcementPage.getNumber() + 1
            ))
            .build()
        );
    }
    
    // 2.12. Create Announcements for specific subject
    // POST /api/v1/subjects/:subject/announcements
    @PreAuthorize("hasAnyAuthority('CREATE_ANNOUNCEMENT', 'FULL_ACCESS')")
    @PostMapping("/subjects/{subject}/announcements")
    public ResponseEntity<ApiResponse<List<AnnouncementResponseDTO>>> createAnnouncements(
            @PathVariable SUBJECT subject,
            @RequestBody CreateAnnouncementRequestDTO request) {

        if (request.baanIds().isEmpty()) {
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", new ArrayList<>()));
        }
        List<Announcement> announcements = announcementService.createAnnouncements(subject, request.baanIds(), request.topic(), request.message());
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", ClassroomDTOMapper.toAnnouncementResponseList(announcements)));
    }

    // 2.13. Delete Announcement(s)
    // DELETE /api/v1/announcements
    @PreAuthorize("hasAnyAuthority('DELETE_ANNOUNCEMENT', 'FULL_ACCESS')")
    @DeleteMapping("/announcements")
    public ResponseEntity<Void> deleteAnnouncements(
        @RequestBody DeleteAnnouncementRequestDTO request
    ) {
        for(Long id : request.announcementIds()){
            announcementService.deleteAnnouncement(id);
        }
        return ResponseEntity.noContent().build(); // 204 no content
    }
}
