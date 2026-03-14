package com.fecamp19.backend.services.iam;

import com.fecamp19.backend.dtos.iam.request.LinkLineRequestDTO;
import com.fecamp19.backend.dtos.iam.request.UpdateProfileRequestDTO;
import com.fecamp19.backend.dtos.iam.response.CamperProfileDTO;
import com.fecamp19.backend.dtos.iam.response.LinkLineResponseDTO;
import com.fecamp19.backend.dtos.iam.response.StaffProfileDTO;
import com.fecamp19.backend.dtos.iam.response.UserProfileResponseDTO;
import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserProfileService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CamperRepository camperRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    public CamperProfileDTO camperToDTO(Long userId, Camper camper) {
        return CamperProfileDTO.builder()
                .profileType(PROFILETYPE.CAMPER.toString())
                .userId(userId)
                .name(camper.getName())
                .surname(camper.getSurname())
                .nickname(camper.getNickname())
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
                .build();
    }

    public StaffProfileDTO staffToDTO(Long userId, Staff staff) {
        return StaffProfileDTO.builder()
                .profileType(PROFILETYPE.STAFF.toString())
                .userId(userId)
                .name(staff.getName())
                .surname(staff.getSurname())
                .nickname(staff.getNickname())
                .contactTel(staff.getContactTel())
                .contactEmail(staff.getContactEmail())
                .idLine(staff.getIdLine())
                .feYear(staff.getFeYear())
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
            return camperToDTO(userId, camper);
        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            return staffToDTO(userId, staff);
        } else  {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
        }
    }

    public UserProfileResponseDTO updateProfile(Long user_id, UpdateProfileRequestDTO dto) {
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (user.getProfileType().equals(PROFILETYPE.CAMPER)) {
            Camper camper = user.getCamper();
            camper.setNickname(dto.nickname());
            camper.setContactEmail(dto.contactEmail());
            camper.setParentTel(dto.parentTel());
            camper.setParentRelation(dto.parentRelation());
            camper.setSchool(dto.school());
            Camper updateCamper = camperRepository.save(camper);
            return camperToDTO(user_id, updateCamper);

        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            staff.setNickname(dto.nickname());
            staff.setContactEmail(dto.contactEmail());
            staff.setContactTel(dto.contactTel());
            Staff updateStaff = staffRepository.save(staff);
            return staffToDTO(user_id, updateStaff);

        } else {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid user profile");
        }
    }

    public LinkLineResponseDTO linkLine(LinkLineRequestDTO dto) {
        boolean existsInCamper = camperRepository.existsByIdLine(dto.lineUserId());
        boolean existsInStaff = staffRepository.existsByIdLine(dto.lineUserId());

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
            camper.setIdLine(dto.lineUserId());
            camperRepository.save(camper);
        } else if (user.getProfileType().equals(PROFILETYPE.STAFF)) {
            Staff staff = user.getStaff();
            staff.setIdLine(dto.lineUserId());
            staffRepository.save(staff);
        }
        return  new LinkLineResponseDTO("Line profile created");
    }
}
