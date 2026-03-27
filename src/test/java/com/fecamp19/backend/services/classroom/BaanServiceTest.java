package com.fecamp19.backend.services.classroom;

import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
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

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BaanServiceTest {

    @Mock
    private BaanRepository baanRepository;
    @Mock
    private StaffRepository staffRepository;
    @Mock
    private CamperRepository camperRepository;

    @InjectMocks
    private BaanService baanService;

    private Baan mockBaan;
    private Long staffId = 1L;
    private Long camperId = 2L;

    @BeforeEach
    void setUp() {
        mockBaan = Baan.builder().title("mockBaan").build();
        mockBaan.setId(100L);
    }

    @Test
    @DisplayName("Staff: should return all baans when baanId is not sent")
    void staffRequestAllBaans() {
        // Mock Staff repo will return true, and Mock baan repo will return two baans.
        when(staffRepository.existsById(staffId)).thenReturn(true);
        when(baanRepository.findAll(any(Sort.class))).thenReturn(List.of(mockBaan, new Baan()));

        List<Baan> result = baanService.getBaansForCurrentUser(null, staffId, "asc");

        // Assert (expected 2 baans, and called baan repo)
        assertThat(result).hasSize(2);
        verify(baanRepository, times(1)).findAll(any(Sort.class));
    }

    @Test
    @DisplayName("Staff: should return a baan when baanId is sent")
    void staffRequestSpecificBaan() {
        when(staffRepository.existsById(staffId)).thenReturn(true);
        when(baanRepository.findById(100L)).thenReturn(Optional.of(mockBaan));

        List<Baan> result = baanService.getBaansForCurrentUser(100L, staffId, "asc");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("mockBaan");
    }

    @Test
    @DisplayName("Camper: return a baan that camper is in")
    void camperRequestBaan() {
        Camper camper = new Camper();
        camper.setBaan(mockBaan);
        
        when(staffRepository.existsById(camperId)).thenReturn(false);
        when(camperRepository.findById(camperId)).thenReturn(Optional.of(camper));

        List<Baan> result = baanService.getBaansForCurrentUser(null, camperId, "asc");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(100L);
        verify(baanRepository, never()).findAll(any(Sort.class)); // shoud not call findAll
    }

    @Test
    @DisplayName("Error: when user is not found in both staff and camper")
    void userNotFoundShouldThrowUnauthorized() {
        when(staffRepository.existsById(99L)).thenReturn(false);
        when(camperRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> baanService.getBaansForCurrentUser(null, 99L, "asc"))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Unauthorized");
    }

    @Test
    @DisplayName("Error: when asking for baanId which is not found")
    void baanNotFoundShouldThrowNotFound() {
        when(staffRepository.existsById(staffId)).thenReturn(true);
        when(baanRepository.findById(404L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> baanService.getBaansForCurrentUser(404L, staffId, "asc"))
                .isInstanceOf(ResponseStatusException.class)
                .hasMessageContaining("Baan not found");
    }
}