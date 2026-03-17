package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.dtos.line.response.LineNotifyResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.repositories.classroom.AnnouncementRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;

import com.fecamp19.backend.services.webapi.ApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

@Service
public class AnnouncementService {
    @Autowired
    private AnnouncementRepository announcementRepository;
    @Autowired
    private ClassroomRepository classroomRepository;
    @Autowired
    private ApiService apiService;

    public Page<Announcement> findAnnouncement(String baanTitle, SUBJECT subject, int page, int limit, String sortBy, String sortDirection){
        Sort sort = "desc".equalsIgnoreCase(sortDirection)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return announcementRepository.findByBaanAndSubject(baanTitle, subject, pageable);
    }

    @Transactional
    public Announcement createAnnouncement(SUBJECT subject, Long baanId, String topic, String message){
        Classroom classroom = classroomRepository.findByBaanIdAndSubject(baanId, subject)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Baan or Subject not found"));
        Announcement announcement = Announcement.builder()
                .classroom(classroom)
                .topic(topic)
                .message(message)
                .build();
        Announcement savedAnnouncement = announcementRepository.save(announcement);
        apiService.postLineNotify(savedAnnouncement).subscribe();
        return savedAnnouncement;
    }

    public void deleteAnnouncement(Long id){
        announcementRepository.deleteById(id);
    }

}
