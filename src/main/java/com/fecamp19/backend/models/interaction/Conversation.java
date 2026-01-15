package com.fecamp19.backend.models.interaction;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "conversation")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "conversation_id"))
public class Conversation extends BaseEntity {
}
