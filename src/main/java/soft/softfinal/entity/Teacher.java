package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_teachers")
@Getter
@Setter
public class Teacher extends BaseEntity {

    @OneToOne
    private User user;

    @Column(name = "academic_rank")
    private String academicRank;

    @ManyToOne
    private Faculty faculty;
}

