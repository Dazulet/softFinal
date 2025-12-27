package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_schedules")
@Getter
@Setter
public class Schedule extends BaseEntity {

    @ManyToOne
    private Course course;

    @ManyToOne
    private Teacher teacher;

    @ManyToOne
    private StudentGroup group;

    @Column(name = "lesson_day")
    private String lessonDay;

    @Column(name = "lesson_time")
    private String lessonTime;

    @Column(name = "room")
    private String room;
}

