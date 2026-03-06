package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.repositories.classroom.AnnouncementRepository;
import com.fecamp19.backend.repositories.classroom.projections.AnnouncementDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AnnouncementService {
    @Autowired
    private AnnouncementRepository announcementRepository;

    public Page<AnnouncementDto> findAnnouncement(String baanTitle, SUBJECT subject, int page, int limit, String sortBy, String sortDirection){
        Sort sort = sortDirection.equalsIgnoreCase(Sort.Direction.ASC.name()) ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, limit, sort);
        return announcementRepository.findByBaanAndSubject(baanTitle, subject, pageable);
    }

    public Announcement createAnnouncement(Announcement announcement){
        return new Announcement();
    }

    public void deleteAnnouncement(Long id){
        return;
    }
}
