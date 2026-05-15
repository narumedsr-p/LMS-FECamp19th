package com.fecamp19.backend.models.iam;

import java.util.List;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.enums.ENGINEERDEPARTMENT;
import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.classroom.Baan;
import com.fecamp19.backend.models.classroom.ClassroomStaff;
import com.fecamp19.backend.models.interaction.Remark;
import com.fecamp19.backend.models.interaction.RemarkVisitTime;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    @OneToMany(mappedBy = "staff")
    private List<ClassroomStaff> classroomStaffs;

    @Column(name = "gender")
    private String gender;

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

    // LINE social handle from registration form (e.g. "np12345"). Contact info only.
    @Column(name = "id_line")
    private String idLine;

    // LINE chatbot user ID (format: Uxxxxxxxx). Set via POST /api/line/users
    // when the user links their LINE account through the chatbot. NULL until then.
    @Column(name = "line_user_id")
    private String lineUserId;

    @Column(name = "fe_year")
    private Integer feYear;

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