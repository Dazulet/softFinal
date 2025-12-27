package soft.softfinal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "t_groups")
@Getter
@Setter
public class StudentGroup extends BaseEntity {

    @Column(name = "name")
    private String name;

    @ManyToOne
    private Faculty faculty;
}
