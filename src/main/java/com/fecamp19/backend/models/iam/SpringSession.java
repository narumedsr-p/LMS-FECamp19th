package com.fecamp19.backend.models.iam;
import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "SPRING_SESSION", indexes = {
        @Index(name = "SPRING_SESSION_IX1", columnList = "EXPIRY_TIME"),
        @Index(name = "SPRING_SESSION_IX2", columnList = "PRINCIPAL_NAME")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SpringSession {

    @Id
    @Column(name = "primary_id", length = 36, nullable = false)
    private String primaryId;

    @Column(name = "session_id", length = 36, nullable = false, unique = true)
    private String sessionId;

    @Column(name = "creation_time", nullable = false)
    private Long creationTime;

    @Column(name = "last_access_time", nullable = false)
    private Long lastAccessTime;

    @Column(name = "max_inactive_interval", nullable = false)
    private Integer maxInactiveInterval;

    @Column(name = "expiry_time", nullable = false)
    private Long expiryTime;

    @Column(name = "principal_name", length = 100)
    private String principalName;

    @OneToMany(mappedBy = "session", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SpringSessionAttribute> attributes;
}
