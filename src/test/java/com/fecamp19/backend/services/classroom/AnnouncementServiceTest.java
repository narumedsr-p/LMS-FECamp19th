package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.Announcement;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.repositories.classroom.AnnouncementRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.services.webapi.ApiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AnnouncementServiceTest {

    @Mock
    private AnnouncementRepository announcementRepository;
    @Mock
    private ClassroomRepository classroomRepository;
    @Mock
    private ApiService apiService;

    @InjectMocks
    private AnnouncementService announcementService;

    private Classroom mockClassroom;
    private Announcement mockAnnouncement;

    @BeforeEach
    void setUp() {
        mockClassroom = Classroom.builder().subject(SUBJECT.MATHS).build();
        mockClassroom.setId(10L);

        mockAnnouncement = Announcement.builder()
                .topic("Test Topic")
                .classroom(mockClassroom)
                .build();
        mockAnnouncement.setId(100L);
    }

    @Test
    @DisplayName("Find Announcement: should return paged results with correct sorting")
    void findAnnouncementSuccess() {
        Pageable pageable = PageRequest.of(0, 5, Sort.by("createdAt").descending());
        Page<Announcement> announcementPage = new PageImpl<>(List.of(mockAnnouncement));
        
        when(announcementRepository.findByBaanAndSubject(eq("Baan 1"), eq(SUBJECT.MATHS), eq(pageable)))
                .thenReturn(announcementPage);

        Page<Announcement> result = announcementService.findAnnouncement("Baan 1", SUBJECT.MATHS, 0, 5, "desc");

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getTopic()).isEqualTo("Test Topic");
        verify(announcementRepository).findByBaanAndSubject(eq("Baan 1"), eq(SUBJECT.MATHS), argThat(p -> 
            p.getSort().getOrderFor("createdAt").getDirection().isDescending()
        ));
    }

    @Test
    @DisplayName("Create Announcements: should save all and trigger Line Notify")
    void createAnnouncementsSuccess() {
        List<Long> baanIds = List.of(1L, 2L);
        when(classroomRepository.findByBaanIdAndSubject(anyLong(), eq(SUBJECT.MATHS)))
                .thenReturn(Optional.of(mockClassroom));
        when(announcementRepository.saveAll(anyList())).thenReturn(List.of(mockAnnouncement, mockAnnouncement));
        
        when(apiService.postLineNotify(any(Announcement.class))).thenReturn(Mono.empty());

        List<Announcement> results = announcementService.createAnnouncements(SUBJECT.MATHS, baanIds, "Topic", "Msg");

        assertThat(results).hasSize(2);
        verify(classroomRepository, times(2)).findByBaanIdAndSubject(anyLong(), eq(SUBJECT.MATHS));
        verify(announcementRepository).saveAll(anyList());
        verify(apiService, times(2)).postLineNotify(any(Announcement.class));
    }

    @Test
    @DisplayName("Create Announcements Error: should throw exception if classroom is not found in a Baan")
    void createAnnouncementsFailClassroomNotFound() {
        List<Long> baanIds = List.of(1L);
        when(classroomRepository.findByBaanIdAndSubject(1L, SUBJECT.MATHS)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> announcementService.createAnnouncements(SUBJECT.MATHS, baanIds, "Topic", "Msg"))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Classroom not found in BaanId: 1");
        
        verify(announcementRepository, never()).saveAll(anyList());
    }

    @Test
    @DisplayName("Delete Announcement: should call repository delete")
    void deleteAnnouncementSuccess() {
        announcementService.deleteAnnouncement(100L);

        verify(announcementRepository, times(1)).deleteById(100L);
    }
}