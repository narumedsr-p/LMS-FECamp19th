package com.fecamp19.backend.services.classroom;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    public List<Baan> getBaansForCurrentUser(Long baanId, Long userId, String sortByOrder) {
        return new ArrayList<Baan>();
    }
}
