package com.fecamp19.backend.services.classroom;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fecamp19.backend.dtos.request.classroom.CreateClassroomRequest;
import com.fecamp19.backend.dtos.response.classroom.BaanResponse;
import com.fecamp19.backend.dtos.response.classroom.ClassroomResponse;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.repositories.classroom.BaanRepository;

@Service
public class BaanService {
    @Autowired
    private BaanRepository baanRepository;

    public List<Baan> findAllBaan(String sortDirection){ return new ArrayList<>(); }

    public Baan findBaanById(Long id){ return new Baan(); }

    public Baan findBaanByUserId(Long userId){
        return new Baan();
    }
    
    public List<BaanResponse> getBaansForCurrentUser(String baanId, String sortByOrder) {
        return new ArrayList<BaanResponse>();
    }

    public List<ClassroomResponse> getClassroomsByBaanId(String baanId, String subject, String sortByOrder) {
        return new ArrayList<ClassroomResponse>();
    }

    public List<ClassroomResponse> createNewClassroom(String baanId, CreateClassroomRequest classroomRequest) {
        return new ArrayList<ClassroomResponse>();
    }

    // helper func (still have pb)
    private BaanResponse mapToResponse(Baan baan) {
        return BaanResponse.builder()
                // .baanId(baan.getId()) // Long id from BaseEntity but string baanId in BaanResponse 
                .title(baan.getTitle())
                .description(baan.getDescription())
                .scheduleUrl(baan.getScheduleUrl())
                .build();
    }
}
