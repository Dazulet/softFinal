package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScheduleRequestDTO {
    private Long courseId;
    private Long teacherId;
    private Long groupId;
    private String lessonDay;
    private String lessonTime;
    private String room;
}
