package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScheduleResponseDTO {
    private Long id;
    private CourseResponseDTO course;
    private TeacherResponseDTO teacher;
    private StudentGroupResponseDTO group;
    private String lessonDay;
    private String lessonTime;
    private String room;
}

