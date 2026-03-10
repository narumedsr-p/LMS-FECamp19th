package com.fecamp19.backend.repositories.interaction;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.Remark;

@Repository
public interface RemarkRepository extends JpaRepository<Remark, Long> {
    @Query("SELECT r FROM Remark r WHERE r.camper.id = :camperId")
    List<Remark> findAllByCamperId(@Param("camperId") Long camperId);
}
