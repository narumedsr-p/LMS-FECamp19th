package com.fecamp19.backend.models.iam;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;
import java.io.Serializable;

@Embeddable
@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor
public class SpringSessionAttributeId implements Serializable {
    @Column(name = "session_primary_id")
    private String sessionPrimaryId;

    @Column(name = "attribute_name")
    private String attributeName;
}