package com.fecamp19.backend.services.interactions;

import java.time.LocalDateTime;
import static java.time.LocalDateTime.now;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.interactions.request.CreateRemarkRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.GetAllRemarkQueryDTO;
import com.fecamp19.backend.dtos.interactions.response.CreateRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetCountRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.UpsertRemarkVisitTimeResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.CountRemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.RemarkResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.RemarkVisitTimeDTO;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Remark;
import com.fecamp19.backend.models.interaction.RemarkVisitTime;
import com.fecamp19.backend.models.interaction.RemarkVisitTimePK;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.RemarkRepository;
import com.fecamp19.backend.repositories.interaction.RemarkVisitTimeRepository;

@Service
public class RemarkService {
    @Autowired
    private RemarkRepository remarkRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private StaffRepository staffRepository;
    @Autowired
    private CamperRepository camperRepository;
    @Autowired
    private RemarkVisitTimeRepository remarkVisitTimeRepository;

    private RemarkResponseDTO convertRemarkToDTO(Remark remark) {
        return new RemarkResponseDTO(
            remark.getId(),
            remark.getStaff().getId(),
            remark.getCamper().getId(),
            remark.getStaff().getNickname(),
            remark.getNote(),
            remark.getCreatedAt().toString()
        );
    }

    public GetAllRemarkResponseDTO getAllRemarks(Long userId, Long camperId, GetAllRemarkQueryDTO query) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        Staff staff = staffRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to access remarks."));

        Camper camper = camperRepository.findById(camperId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid camper id."));

        // Set<UserRole> roles = user.getRoles();
        // boolean isNotForbidden = false;
        // for(UserRole userRole : roles) {
        //     String roleName = userRole.getRole().getRoleName();
        //     isNotForbidden |= (roleName.equals("Board") || roleName.equals("Register") || roleName.equals("Nurse")); // Only Board, Register, Nurse can access remarks
        // }
        // if(!isNotForbidden) {
        //     throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to access remarks.");
        // }
        
        List<Remark> remarks = remarkRepository.findAllByCamperId(camperId);
        if(query.sortByOrder() != null && query.sortByOrder().equals("asc")) {
            remarks.sort((r1, r2) -> r1.getCreatedAt().compareTo(r2.getCreatedAt()));
        } else { // handle desc and default case
            remarks.sort((r1, r2) -> r2.getCreatedAt().compareTo(r1.getCreatedAt()));
        }
        return new GetAllRemarkResponseDTO("success", remarks.stream().map(this::convertRemarkToDTO).toList());
    }

    public GetCountRemarkResponseDTO countRemarks(Long userId, Long camperId) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        Staff staff = staffRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to access remarks."));

        Camper camper = camperRepository.findById(camperId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid camper id."));

        List<Remark> remarks = remarkRepository.findAllByCamperId(camperId);
        return new GetCountRemarkResponseDTO("success", new CountRemarkResponseDTO(camperId, (long)remarks.size()));
    }

    public CreateRemarkResponseDTO createRemark(Long userId, Long camperId, CreateRemarkRequestDTO dto) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        Staff staff = staffRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to create remark."));
        
        Camper camper = camperRepository.findById(camperId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid camper id"));
        
        Remark remarkToInsert = Remark.builder()
            .staff(staff)
            .camper(camper)
            .note(dto.note())
            .build();

        Remark result = remarkRepository.save(remarkToInsert);
        return new CreateRemarkResponseDTO("success", this.convertRemarkToDTO(result));
    }

    public void deleteRemark(Long userId, Long remarkId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        Staff staff = staffRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to delete remark."));

        Remark remarkToDelete = remarkRepository.findById(remarkId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid remark id."));
        
        remarkRepository.delete(remarkToDelete);
        return;
    }

    public UpsertRemarkVisitTimeResponseDTO upsertRemark(Long userId, Long camperId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        Staff staff = staffRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to upsert remark."));
        
        Camper camper = camperRepository.findById(camperId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid camper id"));

        RemarkVisitTime remarkVisitTime = remarkVisitTimeRepository.findByCamperIdAndStaffId(camperId, userId);

        LocalDateTime lastVisitTime;

        if(remarkVisitTime == null) {
            RemarkVisitTime newVisitTime = RemarkVisitTime.builder()
                .id(new RemarkVisitTimePK(staff.getId(), camper.getId()))
                .camper(camper)
                .staff(staff)
                .visitAt(now())
                .build();
            lastVisitTime = newVisitTime.getVisitAt();
            try {
                remarkVisitTime = remarkVisitTimeRepository.saveAndFlush(newVisitTime);
            } catch (DataIntegrityViolationException e) {
                // concurrent insert: re-fetch and update instead
                remarkVisitTime = remarkVisitTimeRepository.findByCamperIdAndStaffId(camperId, userId);
                lastVisitTime = remarkVisitTime.getVisitAt();
                remarkVisitTime.setVisitAt(now());
                remarkVisitTime = remarkVisitTimeRepository.save(remarkVisitTime);
            }
        } else {
            lastVisitTime = remarkVisitTime.getVisitAt();
            remarkVisitTime.setVisitAt(now());
            remarkVisitTime = remarkVisitTimeRepository.save(remarkVisitTime);
        }

        return new UpsertRemarkVisitTimeResponseDTO("status", new RemarkVisitTimeDTO(lastVisitTime.toString(), remarkVisitTime.getVisitAt().toString()));
    }
}   
