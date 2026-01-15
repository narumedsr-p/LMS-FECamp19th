package com.fecamp19.backend.models.classroom;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;


@Entity
@Table(name = "material")
@Getter
@Setter
@NoArgsConstructor
//@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "material_id"))
public class Material extends BaseEntity {
}
