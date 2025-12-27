package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_attendance")
@Getter
@Setter
public class Attendance extends BaseEntity {

    @ManyToOne
    private Student student;

    @ManyToOne
    private Schedule schedule;

    @Column(name = "date")
    private String date;

    @Column(name = "is_present")
    private boolean present;
}

