package com.fecamp19.backend.models.interaction;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import com.fecamp19.backend.models.BaseEntity;
import com.fecamp19.backend.models.iam.Camper;
import com.fecamp19.backend.models.iam.Staff;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "remark")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@AttributeOverride(name = "id", column = @Column(name = "remark_id"))
public class Remark extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "staff_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Staff staff;

    @ManyToOne
    @JoinColumn(name = "camper_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Camper camper;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String note;
    
}
