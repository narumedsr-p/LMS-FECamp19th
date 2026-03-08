package com.fecamp19.backend.repositories.interaction;

import com.fecamp19.backend.models.interaction.Board;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    @NullMarked
    Page<Board> findAll(Pageable pageable);

    // Find all Board that creator_id = user_id
    Page<Board> findByCreatorId(Long userId, Pageable pageable);
}
