package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.dtos.line.response.LineNotifyResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.classroom.Material;
import com.fecamp19.backend.repositories.classroom.AnnouncementRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;

import com.fecamp19.backend.services.webapi.ApiService;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AnnouncementService {
    @Autowired
    private AnnouncementRepository announcementRepository;
    @Autowired
    private ClassroomRepository classroomRepository;
    @Autowired
    private ApiService apiService;

    public Page<Announcement> findAnnouncement(String baanTitle, SUBJECT subject, int page, int limit, String sortByOrder){
        Sort sort = "asc".equalsIgnoreCase(sortByOrder)
                ? Sort.by("createdAt").ascending()
                : Sort.by("createdAt").descending();

        page = Math.max(page, 0);
        limit = Math.max(limit, 1);

        Pageable pageable = PageRequest.of(page, limit, sort);
        return announcementRepository.findByBaanAndSubject(baanTitle, subject, pageable);
    }

    @Transactional
    public List<Announcement> createAnnouncements(SUBJECT subject, List<Long> baanIds, String topic, String message){
        List<Announcement> announcements = baanIds.stream().map(
                (baanId) -> {
                    Classroom classroom = classroomRepository.findByBaanIdAndSubject(baanId, subject)
                            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Classroom not found in BaanId: " + baanId.toString()));
                    return Announcement.builder()
                            .classroom(classroom)
                            .topic(topic)
                            .message(message)
                            .build();
                }).toList();
        List<Announcement> savedAnnouncements = announcementRepository.saveAll(announcements);
        savedAnnouncements.forEach((announcement -> apiService.postLineNotify(announcement).subscribe()));
        return savedAnnouncements;
    }

    public void deleteAnnouncement(Long id){
        announcementRepository.deleteById(id);
    }

}
