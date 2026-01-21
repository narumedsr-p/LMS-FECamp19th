package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.models.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import com.fecamp19.backend.enums.PROFILETYPE;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @OneToOne(mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Staff staff;

    @OneToOne(mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Camper camper;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "profile_type")
    @Enumerated(EnumType.STRING)
    private PROFILETYPE profileType;

}
