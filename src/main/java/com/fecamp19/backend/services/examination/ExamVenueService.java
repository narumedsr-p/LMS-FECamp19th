package com.fecamp19.backend.services.examination;

import com.fecamp19.backend.dtos.examination.response.ExamVenueResponseDTO;
import com.fecamp19.backend.models.examination.ExamVenue;
import com.fecamp19.backend.repositories.examination.ExamVenueRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
@Transactional(readOnly = true)
public class ExamVenueService {

    @Autowired
    private ExamVenueRepository examVenueRepository;
    @Autowired
    private CamperRepository camperRepository;

    public ExamVenueResponseDTO getExamVenueByCamperId(Long camperId) {
        if (!camperRepository.existsById(camperId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper with ID " + camperId + " not found");
        }
        ExamVenue examVenue = examVenueRepository.findByCamperId(camperId);
        if (examVenue == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Camper " + camperId + ": Examination venue not found");
        }
        return new ExamVenueResponseDTO(
                examVenue.getExamId(),
                examVenue.getBuilding(),
                examVenue.getRoom(),
                examVenue.getSeat()
        );
    }
}

