package com.fecamp19.backend.models.iam;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "SPRING_SESSION_ATTRIBUTES")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SpringSessionAttribute {

    @EmbeddedId
    private SpringSessionAttributeId id;

    @MapsId("session_primary_id")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_primary_id", referencedColumnName = "primary_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private SpringSession session;

    @Lob
    @Column(name = "attribute_bytes", nullable = false)
    @JdbcTypeCode(SqlTypes.BINARY)
    private byte[] attributeBytes;
}
