package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.dtos.request.classroom.CreateAnnouncementRequest;
import com.fecamp19.backend.dtos.response.classroom.AnnouncementResponse;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.repositories.classroom.AnnouncementRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class AnnouncementService {
    @Autowired
    private AnnouncementRepository announcementRepository;

    public Page<AnnouncementResponse> findAnnouncement(String baanTitle, SUBJECT subject, int page, int limit, String sortBy, String sortDirection){
        Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return announcementRepository.findByBaanAndSubject(baanTitle, subject, pageable).map(proj -> {
            Announcement a = proj.getAnnouncement();

            return AnnouncementResponse.builder()
                .announcementId(a.getId())
                .topic(a.getTopic())
                .message(a.getMessage())
                .createdAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())
                .baan(proj.getBaan()) 
                .subject(proj.getSubject())
                .baanId(a.getClassroom().getBaan().getId())
                .classId(a.getClassroom().getId())
                .build();
        });
    }

    public List<AnnouncementResponse> createAnnouncements(SUBJECT subject, CreateAnnouncementRequest announcementRequest){
        return new ArrayList<AnnouncementResponse>();
    }

    public void deleteAnnouncements(List<Long> ids){
        return;
    }

    private AnnouncementResponse mapToResponse(Announcement a) {
        return AnnouncementResponse.builder()
                .announcementId(a.getId())
                .baanId(a.getClassroom().getBaan().getId())
                .baan(a.getClassroom().getBaan().getTitle())
                .classId(a.getClassroom().getId())
                .subject(a.getClassroom().getSubject())
                .topic(a.getTopic())
                .message(a.getMessage())
                .createdAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())
                .build();
    }
}
