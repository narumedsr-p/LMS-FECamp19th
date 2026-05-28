package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.dtos.iam.request.LinkLineRequestDTO;
import com.fecamp19.backend.dtos.iam.request.UpdateProfileRequestDTO;
import com.fecamp19.backend.dtos.iam.response.*;
import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.enums.ROLE;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.CamperWithRemarkCount;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.RemarkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class UserProfileService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CamperRepository camperRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private BaanRepository baanRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RemarkRepository remarkRepository;

    public CamperProfileDTO camperToDTO(Long userId, Camper camper, Baan baan) {
        return camperToDTO(userId, camper, baan, remarkRepository.countByCamper_Id(camper.getId()));
    }

    private CamperProfileDTO camperToDTO(Long userId, Camper camper, Baan baan, Long totalRemarks) {
        return camperToDTO(userId, camper, baan, totalRemarks, 0L);
    }

    private CamperProfileDTO camperToDTO(Long userId, Camper camper, Baan baan, Long totalRemarks, Long unreadRemarks) {
        BaanDTO baanDTO = null;
        if (baan != null) {
            baanDTO = BaanDTO.builder()
                    .baan_id(baan.getId())
                    .baan_name(baan.getTitle())
                    .build();
        }
        return CamperProfileDTO.builder()
                .profileType(PROFILETYPE.CAMPER.toString())
                .userId(userId)
                .baan(baanDTO)
                .gender(camper.getGender())
                .name(camper.getName())
                .surname(camper.getSurname())
                .nickname(camper.getNickname())
                .examId(camper.getExamId())
                .contactTel(camper.getContactTel())
                .parentTel(camper.getParentTel())
                .parentRelation(camper.getParentRelation())
                .school(camper.getSchool())
                .contactEmail(camper.getContactEmail())
                .idLine(camper.getIdLine())
                .medicine(camper.getMedicine())
                .medicalCondition(camper.getMedicalCondition())
                .drugAllergy(camper.getDrugAllergy())
                .foodInfo(camper.getFoodInfo())
                .shirtSize(camper.getShirtSize())
                .certificate(camper.getCertificate())
                .topCertificate(camper.getTopCertificate())
                .totalRemarks(totalRemarks)
                .unreadRemarks(unreadRemarks)
                .build();
    }

    public StaffProfileDTO staffToDTO(Long userId, Staff staff,Baan baan) {
        StaffProfileDTO.StaffProfileDTOBuilder builder = StaffProfileDTO.builder();
        if (baan != null){
            BaanDTO baanDTO = BaanDTO.builder()
                    .baan_id(baan.getId())
                    .baan_name(baan.getTitle())
                    .build();
            builder = builder.baan(baanDTO);
        }
        return builder.profileType(PROFILETYPE.STAFF.toString())
                .userId(userId)
                .gender(staff.getGender())
                .name(staff.getName())
                .surname(staff.getSurname())
                .nickname(staff.getNickname())
                .contactTel(staff.getContactTel())
                .contactEmail(staff.getContactEmail())
                .idLine(staff.getIdLine())
                .feYear(staff.getFeYear())
                .engineerDepartment(staff.getEngineerDepartment() != null ? staff.getEngineerDepartment().toString() : null)
                .medicine(staff.getMedicine())
                .medicalCondition(staff.getMedicalCondition())
                .drugAllergy(staff.getDrugAllergy())
                .foodInfo(staff.getFoodInfo())
                .shirtSize(staff.getShirtSize())
                .build();
    }

    public UserProfileResponseDTO getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
            Camper camper = user.getCamper();
            return camperToDTO(userId, camper,camper.getBaan());
        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            return staffToDTO(userId, staff,staff.getBaan());
        } else  {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
        }
    }

    public UserProfileResponseDTO updateProfile(Long userId, UpdateProfileRequestDTO dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
            Camper camper = user.getCamper();
            camper.setNickname(dto.nickname());
            camper.setContactEmail(dto.contactEmail());
            camper.setParentTel(dto.parentTel());
            camper.setParentRelation(dto.parentRelation());
            camper.setSchool(dto.school());
            camper.setCertificate(dto.certificate());
            Camper updateCamper = camperRepository.save(camper);
            return camperToDTO(userId, updateCamper,updateCamper.getBaan());

        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            staff.setNickname(dto.nickname());
            staff.setContactEmail(dto.contactEmail());
            staff.setContactTel(dto.contactTel());
            Staff updateStaff = staffRepository.save(staff);
            return staffToDTO(userId, updateStaff,updateStaff.getBaan());

        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
        }
    }

    public LinkLineResponseDTO linkLine(LinkLineRequestDTO dto) {
        boolean existsInCamper = camperRepository.existsByLineUserId(dto.lineUserId());
        boolean existsInStaff = staffRepository.existsByLineUserId(dto.lineUserId());

        if (existsInCamper || existsInStaff) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This LINE account is already linked to another user");
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.username(), dto.password())
            );
        } catch (AuthenticationException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Username or password is incorrect");
        }

        User user = userRepository.findByUsername(dto.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
            Camper camper = user.getCamper();
            camper.setLineUserId(dto.lineUserId());
            camperRepository.save(camper);
        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            staff.setLineUserId(dto.lineUserId());
            staffRepository.save(staff);
        }
        return  new LinkLineResponseDTO("Line profile created");
    }

    private static final LocalDateTime REMARK_NEVER_VISITED_AT = LocalDateTime.of(1970, 1, 1, 0, 0);

    public Page<UserProfileResponseDTO> findCampers(Long staffId, Long baanId, String searchString, String sortBy, String sortByOrder, int page, int limit) {
        sortBy = switch (sortBy.toLowerCase()) {
            case "name" -> "name";
            case "surname" -> "surname";
            case "nickname" -> "nickname";
            case "school" -> "school";
            case "userid" -> "user.id";
            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sortBy. Allowed values: name, surname, nickname, school, userId"
            );
        };

        page = Math.max(page, 0);
        limit = Math.max(limit, 1);

        Sort sort = "desc".equalsIgnoreCase(sortByOrder)
                ? Sort.by(sortBy).descending().and(Sort.by("user.id").descending())
                : Sort.by(sortBy).ascending().and(Sort.by("user.id").ascending());

        searchString = searchString == null ? "" : searchString.trim();
        Pageable pageable = PageRequest.of(page, limit, sort);

        LocalDateTime recentThreshold = LocalDateTime.now().minusHours(12);
        Page<CamperWithRemarkCount> camperPage = baanId == null
                ? camperRepository.findCampersBySearchString(
                        searchString, staffId, recentThreshold, REMARK_NEVER_VISITED_AT, pageable)
                : camperRepository.findCampersByBaanIdAndSearchString(
                        baanId, searchString, staffId, recentThreshold, REMARK_NEVER_VISITED_AT, pageable);

        return camperPage.map(camperWithRemarkCount -> camperToDTO(
                camperWithRemarkCount.getCamper().getId(),
                camperWithRemarkCount.getCamper(),
                camperWithRemarkCount.getCamper().getBaan(),
                camperWithRemarkCount.getTotalRemarks(),
                camperWithRemarkCount.getUnreadRemarks()
        ));
    }

    public Page<UserProfileResponseDTO> findStaffs(
            List<Long> baanIds,
            List<String> roleNames,
            String searchString,
            String sortBy,
            String sortByOrder,
            int page,
            int limit
    ) {
        sortBy = switch (sortBy.toLowerCase()) {
            case "name" -> "name";
            case "surname" -> "surname";
            case "nickname" -> "nickname";
            case "userid" -> "user.id";
            default -> throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sortBy. Allowed values: name, surname, nickname, userId"
            );
        };

        page = Math.max(page, 0);
        limit = Math.max(limit, 1);

        Sort sort = "desc".equalsIgnoreCase(sortByOrder)
                ? Sort.by(sortBy).descending().and(Sort.by("user.id").descending())
                : Sort.by(sortBy).ascending().and(Sort.by("user.id").ascending());

        searchString = searchString == null ? "" : searchString.trim();
        Pageable pageable = PageRequest.of(page, limit, sort);

        boolean hasBaanFilter = baanIds != null && !baanIds.isEmpty();
        List<ROLE> normalizedRoleNames = roleNames == null ? null :
                roleNames.stream()
                        .filter(Objects::nonNull)
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .map(roleName -> {
                            try {
                                return ROLE.valueOf(roleName.toUpperCase());
                            } catch (IllegalArgumentException ex) {
                                throw new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Invalid role. Allowed values: " + Arrays.toString(ROLE.values())
                                );
                            }
                        })
                        .toList();
        boolean hasRoleFilter = normalizedRoleNames != null && !normalizedRoleNames.isEmpty();

        if (!hasBaanFilter && !hasRoleFilter) {
            return staffRepository.findStaffsBySearchString(searchString, pageable)
                    .map(staff -> staffToDTO(staff.getId(), staff, staff.getBaan()));
        }

        if (hasBaanFilter && !hasRoleFilter) {
            return staffRepository.findStaffsByBaanIdsAndSearchString(baanIds, searchString, pageable)
                    .map(staff -> staffToDTO(staff.getId(), staff, staff.getBaan()));
        }

        if (!hasBaanFilter) {
            return staffRepository.findStaffsByRoleNamesAndSearchString(normalizedRoleNames, searchString, pageable)
                    .map(staff -> staffToDTO(staff.getId(), staff, staff.getBaan()));
        }

        return staffRepository.findStaffsByBaanIdsAndRoleNamesAndSearchString(baanIds, normalizedRoleNames, searchString, pageable)
                .map(staff -> staffToDTO(staff.getId(), staff, staff.getBaan()));
    }

    public Optional<Staff> findStaffById(Long id) {
        return staffRepository.findById(id);
    }
}
