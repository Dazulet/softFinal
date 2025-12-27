package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_grades")
@Getter
@Setter
public class Grade extends BaseEntity {

    @ManyToOne
    private Student student;

    @ManyToOne
    private Course course;

    @Column(name = "value")
    private int value;

    @Column(name = "mark_letter")
    private String markLetter;
}

