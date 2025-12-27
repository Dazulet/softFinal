package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AttendanceResponseDTO {
    private Long id;
    private StudentResponseDTO student;
    private ScheduleResponseDTO schedule;
    private String date;
    private boolean present;
}

