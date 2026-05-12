package com.fecamp19.backend.repositories.interaction;

import com.fecamp19.backend.models.interaction.Conversation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    @Query("SELECT c FROM Conversation c LEFT JOIN FETCH c.user u LEFT JOIN FETCH u.camper LEFT JOIN FETCH u.staff WHERE c.board.id = :boardId")
    Page<Conversation> findByBoardId(@Param("boardId") Long boardId, Pageable pageable);
}
