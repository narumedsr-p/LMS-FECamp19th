package com.fecamp19.backend.repositories.classroom.projections;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;

public interface AnnouncementDto {
    Announcement getAnnouncement();
    String getBaan();
    SUBJECT getSubject();
}
