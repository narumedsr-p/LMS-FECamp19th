package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.dtos.iam.response.UserProfileResponseDTO;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.classroom.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.RemarkRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserProfileServiceFindStaffsFiltersTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private CamperRepository camperRepository;

    @Mock
    private StaffRepository staffRepository;

    @Mock
    private BaanRepository baanRepository;

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private RemarkRepository remarkRepository;

    @InjectMocks
    private UserProfileService userProfileService;

    private Staff staff;

    @BeforeEach
    void setUp() {
        Baan baan = Baan.builder()
                .title("Mock Baan")
                .build();
        baan.setId(10L);

        staff = new Staff();
        staff.setId(1L);
        staff.setBaan(baan);
    }

    @Test
    void findStaffs_noFilters_callsSearchOnlyQuery() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Staff> staffPage = new PageImpl<>(List.of(staff), pageable, 1);

        when(staffRepository.findStaffsBySearchString(anyString(), any(Pageable.class))).thenReturn(staffPage);

        Page<UserProfileResponseDTO> result = userProfileService.findStaffs(
                null,
                null,
                "",
                "name",
                "asc",
                0,
                10
        );

        assertThat(result.getContent()).hasSize(1);
        verify(staffRepository, times(1)).findStaffsBySearchString(anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByRoleNamesAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndRoleNamesAndSearchString(anyList(), anyList(), anyString(), any(Pageable.class));
    }

    @Test
    void findStaffs_onlyBaanIds_callsBaanIdsQuery() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Staff> staffPage = new PageImpl<>(List.of(staff), pageable, 1);

        when(staffRepository.findStaffsByBaanIdsAndSearchString(anyList(), anyString(), any(Pageable.class))).thenReturn(staffPage);

        Page<UserProfileResponseDTO> result = userProfileService.findStaffs(
                List.of(1L, 2L),
                null,
                "",
                "name",
                "asc",
                0,
                10
        );

        assertThat(result.getContent()).hasSize(1);
        verify(staffRepository, times(1)).findStaffsByBaanIdsAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsBySearchString(anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByRoleNamesAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndRoleNamesAndSearchString(anyList(), anyList(), anyString(), any(Pageable.class));
    }

    @Test
    void findStaffs_onlyRoleNames_callsRoleNamesQuery() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Staff> staffPage = new PageImpl<>(List.of(staff), pageable, 1);

        when(staffRepository.findStaffsByRoleNamesAndSearchString(anyList(), anyString(), any(Pageable.class))).thenReturn(staffPage);

        Page<UserProfileResponseDTO> result = userProfileService.findStaffs(
                null,
                List.of("Board", "Register"),
                "",
                "name",
                "asc",
                0,
                10
        );

        assertThat(result.getContent()).hasSize(1);
        verify(staffRepository, times(1)).findStaffsByRoleNamesAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsBySearchString(anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndRoleNamesAndSearchString(anyList(), anyList(), anyString(), any(Pageable.class));
    }

    @Test
    void findStaffs_bothFilters_callsCombinedQuery() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Staff> staffPage = new PageImpl<>(List.of(staff), pageable, 1);

        when(staffRepository.findStaffsByBaanIdsAndRoleNamesAndSearchString(anyList(), anyList(), anyString(), any(Pageable.class))).thenReturn(staffPage);

        Page<UserProfileResponseDTO> result = userProfileService.findStaffs(
                List.of(1L, 2L),
                List.of("Board", "Register"),
                "",
                "name",
                "asc",
                0,
                10
        );

        assertThat(result.getContent()).hasSize(1);
        verify(staffRepository, times(1)).findStaffsByBaanIdsAndRoleNamesAndSearchString(anyList(), anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsBySearchString(anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByBaanIdsAndSearchString(anyList(), anyString(), any(Pageable.class));
        verify(staffRepository, never()).findStaffsByRoleNamesAndSearchString(anyList(), anyString(), any(Pageable.class));
    }
}

