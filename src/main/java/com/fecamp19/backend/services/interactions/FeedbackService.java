package com.fecamp19.backend.services.interactions;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.dtos.interactions.request.CreateFeedbackRequestDTO;
import com.fecamp19.backend.dtos.interactions.request.UpdateFeedbackRequestDTO;
import com.fecamp19.backend.dtos.interactions.response.CU_FeedbackResponseDTO;
import com.fecamp19.backend.dtos.interactions.response.GetAllFeedbackResponseDTO;
import com.fecamp19.backend.dtos.interactions.utils.FeedbackResponseDTO;
import com.fecamp19.backend.models.classroom.Classroom;
import com.fecamp19.backend.models.iam.User;
import com.fecamp19.backend.models.interaction.Feedback;
import com.fecamp19.backend.repositories.classroom.ClassroomStaffRepository;
import com.fecamp19.backend.repositories.iam.UserRepository;
import com.fecamp19.backend.repositories.interaction.FeedbackRepository;

import jakarta.transaction.Transactional;

@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ClassroomStaffRepository classroomStaffRepository;

    private FeedbackResponseDTO convertFeedbackToDTO(Feedback feedback) {
        return new FeedbackResponseDTO(
            feedback.getId(),
            feedback.getTitle(),
            feedback.getDescription(),
            feedback.getClassroom() != null ? feedback.getClassroom().getId() : null, // actually we don't have to check but for the sake of integrity.
            feedback.getUpdatedAt().toString()
        );
    }
    
    public GetAllFeedbackResponseDTO getAllFeedbacks(Long userId) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found.")); // Additional to API DOC
        
        // Implement later
        // Set<UserRole> roles = user.getRoles();
        // boolean isNotForbidden = false;
        // for(UserRole userRole : roles) {
        //     System.out.println(userRole.getRole().getRoleName());
        //     isNotForbidden |= userRole.getRole().getRoleName().equals("vck"); // Only VCK can access feedbacks
        // }
        // if(!isNotForbidden) {
        //     throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to access feedbacks.");
        // }
        
        List<Long> classroomIds = classroomStaffRepository.findByUserId(userId).stream().map(
            classroomStaff -> classroomStaff.getClassroom().getId()
        ).toList();
        
        return new GetAllFeedbackResponseDTO("success", feedbackRepository.findAllByClassroomIds(classroomIds).stream().map(
            feedback -> convertFeedbackToDTO(feedback)
        ).toList());
    }

    @Transactional
    public CU_FeedbackResponseDTO createFeedback(Long userId, CreateFeedbackRequestDTO dto) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        // Set<UserRole> roles = user.getRoles();
        // boolean isNotForbidden = false;
        // for(UserRole userRole : roles) {
        //     isNotForbidden |= userRole.getRole().getRoleName().equals("Camper"); // Only Camper can create feedbacks
        // }
        // if(!isNotForbidden || roles.size() > 1) { // roles.size() > 1 ensures that users must be a camper only to create feedback
        //     throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to create feedbacks.");
        // }
        if(user.getCamper() == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Only camper can create feedback.");
        }
        List<Classroom> classroomToInsert = user.getCamper()
            .getBaan()
            .getClassrooms()
            .stream()
            .filter(
                classroom -> classroom.getId().equals(dto.classId())
            ).toList();
        
        if(classroomToInsert.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid class id");
        }

        Feedback feedbackToInsert = Feedback.builder()
            .title(dto.title())
            .description(dto.description())
            .classroom(classroomToInsert.get(0))
            .build();
        
        feedbackRepository.save(feedbackToInsert);

        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, feedbackToInsert.getId() + "");
        
        // return new CU_FeedbackResponseDTO("success", convertFeedbackToDTO(feedbackToInsert));
    }

    // I think update feedback is a bit weird to have.
    public CU_FeedbackResponseDTO updateFeedback(Long userId, Long feedbackId, UpdateFeedbackRequestDTO dto) throws ResponseStatusException {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        
        // Set<UserRole> roles = user.getRoles();
        // boolean isNotForbidden = false;
        // for(UserRole userRole : roles) {
        //     isNotForbidden |= userRole.getRole().getRoleName().equals("Camper"); // Only Camper can update feedbacks
        // }

        // if(!isNotForbidden || roles.size() > 1) { // roles.size() > 1 ensures that users must be a camper only to create feedback
        //     throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have permission to create feedbacks.");
        // }

        Feedback feedbackToUpdate = feedbackRepository.findById(feedbackId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid feedback id."));

        feedbackToUpdate.setTitle(dto.title());
        feedbackToUpdate.setDescription(dto.description());
        feedbackRepository.save(feedbackToUpdate);

        return new CU_FeedbackResponseDTO("success", convertFeedbackToDTO(feedbackToUpdate));
    }

    public void deleteFeedback(Long userId, Long feedbackId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));
        Feedback feedbackToDelete = feedbackRepository.findById(feedbackId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid feedback id."));
        feedbackRepository.delete(feedbackToDelete);
        return;
    }
}
