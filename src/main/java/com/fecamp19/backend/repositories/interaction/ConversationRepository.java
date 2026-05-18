package com.fecamp19.backend.repositories.interaction;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.models.interaction.Conversation;

@Repository
public interface ConversationRepository extends JpaRepository<Conversation, Long> {
    @Query("SELECT c FROM Conversation c where c.board.id = :boardId")
    List<Conversation> findByBoardId(@Param("boardId") Long boardId);
    @Query("SELECT c FROM Conversation c where c.board.id = :boardId")
    List<Conversation> findByBoardId(@Param("boardId") Long boardId, Sort sort);
    @Query("SELECT c FROM Conversation c where c.board.id = :boardId")
    Page<Conversation> findByBoardId(@Param("boardId") Long boardId, Pageable pageable);

    @Query("SELECT DISTINCT c FROM Conversation c LEFT JOIN FETCH c.user u LEFT JOIN FETCH u.camper LEFT JOIN FETCH u.staff WHERE c.board.id IN :boardIds ORDER BY c.createdAt ASC")
    List<Conversation> findByBoardIdInWithUser(@Param("boardIds") List<Long> boardIds);
}
