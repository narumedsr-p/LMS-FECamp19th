package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.dtos.classroom.response.SubjectClassroomResponseDTO;
import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.classroom.*;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomRepository;
import com.fecamp19.backend.repositories.classroom.ClassroomStaffRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClassroomServiceTest {

    @Mock
    private ClassroomRepository classroomRepository;
    @Mock
    private ClassroomStaffRepository classroomStaffRepository;
    @Mock
    private BaanRepository baanRepository;
    @Mock
    private StaffRepository staffRepository;

    @InjectMocks
    private ClassroomService classroomService;

    private Classroom mockClassroom;
    private Baan mockBaan;
    private Staff mockStaff;

    @BeforeEach
    void setUp() {
        mockBaan = Baan.builder().title("Baan 1").build();
        mockBaan.setId(1L);

        mockClassroom = Classroom.builder()
                .subject(SUBJECT.MATHS)
                .baan(mockBaan)
                .build();
        mockClassroom.setId(10L);

        mockStaff = Staff.builder().name("P'Test").build();
        mockStaff.setId(100L);
    }

    @Test
    @DisplayName("Create Classroom: should create successfully when Baan is found")
    void createClassroomSuccess() {
        when(baanRepository.findById(1L)).thenReturn(Optional.of(mockBaan));
        when(classroomRepository.save(any(Classroom.class))).thenReturn(mockClassroom);

        Classroom result = classroomService.createClassroom(1L, SUBJECT.MATHS);

        assertThat(result).isNotNull();
        assertThat(result.getSubject()).isEqualTo(SUBJECT.MATHS);
        verify(classroomRepository).save(any(Classroom.class));
    }

    @Test
    @DisplayName("Create Teacher: should create teacher successfully")
    void createTeacherSuccess() {
        ClassroomStaffPK pk = new ClassroomStaffPK(10L, 100L);
        
        when(classroomRepository.findById(10L)).thenReturn(Optional.of(mockClassroom));
        when(staffRepository.findById(100L)).thenReturn(Optional.of(mockStaff));
        when(classroomStaffRepository.existsById(pk)).thenReturn(false);

        Staff result = classroomService.createTeacher(10L, 100L);

        assertThat(result.getName()).isEqualTo("P'Test");
        verify(classroomStaffRepository).save(any(ClassroomStaff.class));
    }

    @Test
    @DisplayName("Create Teacher Error: should throw exception when staff is already added")
    void createTeacherConflict() {
        ClassroomStaffPK pk = new ClassroomStaffPK(10L, 100L);
        
        when(classroomRepository.findById(10L)).thenReturn(Optional.of(mockClassroom));
        when(staffRepository.findById(100L)).thenReturn(Optional.of(mockStaff));
        when(classroomStaffRepository.existsById(pk)).thenReturn(true);

        assertThatThrownBy(() -> classroomService.createTeacher(10L, 100L))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Staff already assigned");
    }

    @Test
    @DisplayName("Find Classroom by ID: should return classroom when classroom is found")
    void findClassroomByIdSuccess() {
        when(classroomRepository.findById(10L)).thenReturn(Optional.of(mockClassroom));

        Classroom result = classroomService.findClassroomById(10L);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(10L);
        verify(classroomRepository, times(1)).findById(10L);
    }

    @Test
    @DisplayName("Find Classroom by ID: should throw exception when classroom is not fould")
    void findClassroomByIdNotFound() {
        when(classroomRepository.findById(999L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> classroomService.findClassroomById(999L))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Classroom not found");
    }

    @Test
    @DisplayName("Find Classrooms by Baan: should apply correct sorting direction")
    void findClassroomByBaanIdSuccess() {
        when(classroomRepository.findByBaanId(eq(1L), any(Sort.class)))
                .thenReturn(List.of(mockClassroom));

        List<Classroom> results = classroomService.findClassroomByBaanId(1L, "desc");

        assertThat(results).hasSize(1);
        verify(classroomRepository).findByBaanId(eq(1L), argThat(sort -> 
            sort.getOrderFor("subject").getDirection().isDescending()
        ));
    }

    @Test
    @DisplayName("Find by Subjects: should call repository for each subject in the list")
    void findClassroomsBySubjectsSpecific() {
        List<SUBJECT> inputSubjects = List.of(SUBJECT.MATHS, SUBJECT.PHYSICS);
        when(classroomRepository.findBySubject(any(SUBJECT.class))).thenReturn(new ArrayList<>());

        List<SubjectClassroomResponseDTO> results = classroomService.findClassroomsBySubjects(inputSubjects);

        assertThat(results).hasSize(2);
        verify(classroomRepository, times(1)).findBySubject(SUBJECT.MATHS);
        verify(classroomRepository, times(1)).findBySubject(SUBJECT.PHYSICS);
    }

    @Test
    @DisplayName("Find by Subjects: should default to all subjects if input list is empty")
    void findClassroomsBySubjectsEmpty() {
        List<SubjectClassroomResponseDTO> results = classroomService.findClassroomsBySubjects(new ArrayList<>());

        int totalSubjects = SUBJECT.values().length;
        assertThat(results).hasSize(totalSubjects);
        verify(classroomRepository, times(totalSubjects)).findBySubject(any(SUBJECT.class));
    }

    @Test
    @DisplayName("Delete Teacher: should delete successfully when teacher exists")
    void deleteTeacherSuccess() {
        ClassroomStaffPK pk = new ClassroomStaffPK(10L, 100L);
        when(classroomStaffRepository.existsById(pk)).thenReturn(true);

        classroomService.deleteTeacher(10L, 100L);
        
        verify(classroomStaffRepository).deleteById(pk);
    }

    @Test
    @DisplayName("Delete Teacher: should throw exception when staff is not assigned to the classroom")
    void deleteTeacherNotFound() {
        ClassroomStaffPK pk = new ClassroomStaffPK(10L, 100L);
        when(classroomStaffRepository.existsById(pk)).thenReturn(false);

        assertThatThrownBy(() -> classroomService.deleteTeacher(10L, 100L))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Membership not found");
        
        verify(classroomStaffRepository, never()).deleteById(any());
    }

    @Test
    @DisplayName("Delete Classroom: should delete successfully when classroomId exists")
    void deleteClassroomSuccess() {
        when(classroomRepository.existsById(10L)).thenReturn(true);

        classroomService.deleteClassroom(10L);

        verify(classroomRepository).deleteById(10L);
    }

    @Test
    @DisplayName("Delete Classroom: should throw exception when classroomId does not exist")
    void deleteClassroomNotFound() {
        when(classroomRepository.existsById(9L)).thenReturn(false);

        assertThatThrownBy(() -> classroomService.deleteClassroom(9L))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Classroom not found");

        verify(classroomRepository, never()).deleteById(any());
    }
}