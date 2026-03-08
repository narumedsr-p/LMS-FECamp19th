package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.enums.PROFILETYPE;
import com.fecamp19.backend.models.BaseEntity;

import com.fecamp19.backend.models.interaction.Board;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Formula;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    @OneToMany(mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private Set<UserRole> roles;

    @Column(name = "username")
    private String username;

    @Column(name = "password")
    private String password;

    @Column(name = "profile_type")
    @Enumerated(EnumType.STRING)
    private PROFILETYPE profileType;

    @OneToMany(mappedBy = "creator", cascade = CascadeType.ALL)
    private List<Board> boards;

}
