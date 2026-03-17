package com.fecamp19.backend.services.classroom;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;
import com.fecamp19.backend.repositories.classroom.BaanRepository;
import com.fecamp19.backend.repositories.iam.CamperRepository;
import com.fecamp19.backend.repositories.iam.StaffRepository;

@Service
public class BaanService {
    @Autowired
    private BaanRepository baanRepository;
    @Autowired
    private StaffRepository staffRepository;
    @Autowired
    private CamperRepository camperRepository;

    public List<Baan> findAllBaan(String sortDirection) {
        Sort sort = "desc".equalsIgnoreCase(sortDirection)
                ? Sort.by("title").descending()
                : Sort.by("title").ascending();
        return baanRepository.findAll(sort);
    }

    public List<Baan> getBaansForCurrentUser(Long baanId, Long userId, String sortByOrder) {
        List<Baan> baans = new ArrayList<>();
        if (staffRepository.existsById(userId)) {
            if (baanId == null) {
                return findAllBaan(sortByOrder);
            }
            baanRepository.findById(baanId).ifPresent(baans::add);
        } else {
            camperRepository.findById(userId).ifPresentOrElse((camper)->{
                baans.add(camper.getBaan());
            }, ()->{
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Unauthorized");
            });
        }
        if (baans.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Baan not found");
        }
        return baans;
    }
}
