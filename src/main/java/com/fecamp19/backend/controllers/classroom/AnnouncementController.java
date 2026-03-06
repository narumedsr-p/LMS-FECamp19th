package com.fecamp19.backend.controllers.classroom;

import com.fecamp19.backend.services.classroom.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
public class AnnouncementController {
    @Autowired
    private AnnouncementService announcementService;
}
