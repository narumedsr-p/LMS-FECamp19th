package com.fecamp19.backend.repositories.interaction;

import com.fecamp19.backend.models.interaction.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
