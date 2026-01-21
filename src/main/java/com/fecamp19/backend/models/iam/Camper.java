package com.fecamp19.backend.models.iam;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Baan;
import jakarta.persistence.*;
import lombok.*;
import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "camper")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@AllArgsConstructor
@Builder

@AttributeOverride(name = "id", column = @Column(name = "user_id"))

public class Camper extends BaseEntity {

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne
    @JoinColumn(name = "baan_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Baan baan;

    @Column(name = "name")
    private String name;

    @Column(name = "surname")
    private String surname;

    @Column(name = "nickname")
    private String nickname;

    @Column(name = "contact_tel")
    private String contactTel;

    @Column(name = "parent_tel")
    private String parentTel;

    @Column(name = "parent_relation")
    private String parentRelation;

    @Column(name = "school")
    private String school;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "id_line")
    private String idLine;

    @Column(name = "fe_year")
    private int fEYear;

    @Column(name = "health_info")
    private String healthInfo;

    @Column(name = "food_info")
    private String foodInfo;

    @Column(name = "certificate")
    private String certificate;

}


