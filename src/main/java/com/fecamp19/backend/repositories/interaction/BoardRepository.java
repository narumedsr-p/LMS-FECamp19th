package com.fecamp19.backend.repositories.interaction;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fecamp19.backend.enums.SUBJECT;
import com.fecamp19.backend.models.interaction.Board;

@Repository
public interface BoardRepository extends JpaRepository<Board, Long> {
    @Override
    @NullMarked
    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff")
    Page<Board> findAll(Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE b.subject = :subject")
    Page<Board> findBySubject(@Param("subject") SUBJECT subject, Pageable pageable);

    // Find all Board that creator_id = user_id
    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE c.id = :userId")
    Page<Board> findByCreatorId(@Param("userId") Long userId, Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE c.id = :userId AND b.subject = :subject")
    Page<Board> findByCreatorIdAndSubject(@Param("userId") Long userId, @Param("subject") SUBJECT subject, Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE b.resolved = :resolved")
    Page<Board> findByResolved(@Param("resolved") boolean resolved, Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE b.resolved = :resolved AND b.subject = :subject")
    Page<Board> findByResolvedAndSubject(@Param("resolved") boolean resolved, @Param("subject") SUBJECT subject, Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE c.id = :userId AND b.resolved = :resolved")
    Page<Board> findByCreatorIdAndResolved(@Param("userId") Long userId, @Param("resolved") boolean resolved, Pageable pageable);

    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE c.id = :userId AND b.resolved = :resolved AND b.subject = :subject")
    Page<Board> findByCreatorIdAndResolvedAndSubject(@Param("userId") Long userId, @Param("resolved") boolean resolved, @Param("subject") SUBJECT subject, Pageable pageable);

    @Override
    @Query("SELECT b FROM Board b LEFT JOIN FETCH b.creator c LEFT JOIN FETCH c.camper LEFT JOIN FETCH c.staff WHERE b.id = :boardId")
    Optional<Board> findById(@Param("boardId") Long boardId);

    @Query("SELECT b.id, b.updatedAt FROM Board b")
    List<Object[]> findAllIdAndUpdatedAt();
}
