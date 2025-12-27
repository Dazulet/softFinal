package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_students")
@Getter
@Setter
public class Student extends BaseEntity {

    @OneToOne
    private User user;

    @Column(name = "student_id_card")
    private String studentIdCard;

    @ManyToOne
    private StudentGroup group;
}

