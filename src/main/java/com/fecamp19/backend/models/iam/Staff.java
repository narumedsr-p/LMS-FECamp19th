package com.fecamp19.backend.models.iam;

import java.util.List;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Baan;

import jakarta.persistence.*;
import lombok.*;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.interaction.Remark;
import com.fecamp19.backend.models.interaction.RemarkVisitTime;

@Entity
@Table(name = "staff")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
public class Staff extends BaseEntity {

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @ManyToOne
    @JoinColumn(name = "baan_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Baan baan;

    @OneToMany(mappedBy = "staff")
    private List<Remark> remarks;

    @OneToMany(mappedBy = "staff")
    private List<RemarkVisitTime> remarkVisitTimes;

    @Column(name = "name")
    private String name;

    @Column(name = "surname")
    private String surname;

    @Column(name = "nickname")
    private String nickname;

    @Column(name = "contact_tel")
    private String contactTel;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "id_line")
    private String idLine;

    @Column(name = "fE_year")
    private int fEYear;

    @Column(name = "engineer_department")
    @Enumerated(EnumType.STRING)
    private ENGINEERDEPARTMENT engineerDepartment;

    @Column(name = "medicine")
    private String medicine;

    @Column(name = "medical_condition")
    private String medicalCondition;

    @Column(name = "drug_allergy")
    private String drugAllergy;

    @Column(name = "food_info")
    private String foodInfo;

    @Column(name = "shirt_size")
    private String shirtSize;
}