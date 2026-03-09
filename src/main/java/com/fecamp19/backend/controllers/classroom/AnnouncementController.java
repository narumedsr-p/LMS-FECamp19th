package com.fecamp19.backend.controllers.classroom;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fecamp19.backend.dtos.request.classroom.CreateAnnouncementRequest;
import com.fecamp19.backend.dtos.request.classroom.DeleteAnnouncementRequest;
import com.fecamp19.backend.dtos.response.ApiResponse;
import com.fecamp19.backend.dtos.response.classroom.AnnouncementResponse;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.services.classroom.AnnouncementService;


@RestController
@RequestMapping("api/v1")
public class AnnouncementController {
    @Autowired
    private AnnouncementService announcementService;

    // 2.11. Get Announcements
    // GET /api/v1/announcements
    @GetMapping("/annoucements")
    public ResponseEntity<ApiResponse<List<AnnouncementResponse>>> getAnnouncements(
        @RequestParam(required = false) String baan,
        @RequestParam(required = false) SUBJECT subject,
        @RequestParam(defaultValue = "desc") String sortByOrder,
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int limit
    ) {
        Page<AnnouncementResponse> response = announcementService.findAnnouncement(baan, subject, page - 1, limit, "createAt", sortByOrder);
        return ResponseEntity.ok(ApiResponse.<List<AnnouncementResponse>>builder()
            .status("success")
            .data(response.getContent())
            .meta(Map.of(
                "totalItems", response.getTotalElements(), 
                "limit", response.getSize(),
                "totalPages", response.getTotalPages(),
                "currentPage", response.getNumber()
            ))
            .build()
        );
    }
    
    // 2.12. Create Announcements for specific subject
    // POST /api/v1/subject/:subject/announcements
    @PostMapping("/subject/{subject}/announcements")
    public ResponseEntity<ApiResponse<List<AnnouncementResponse>>> createAnnouncements(
            @PathVariable SUBJECT subject,
            @RequestBody CreateAnnouncementRequest request) {

        List<AnnouncementResponse> data = announcementService.createAnnouncements(subject, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>("success", data));
    }

    // 2.13. Delete Announcement(s)
    // DELETE /api/v1/announcements
    @DeleteMapping("/announcements")
    public ResponseEntity<Void> deleteAnnouncements(
        @RequestBody DeleteAnnouncementRequest request
    ) {
        announcementService.deleteAnnouncements(request.announcementIds());
        return ResponseEntity.noContent().build(); // 204 no content
    }
}
