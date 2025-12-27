package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AttendanceRequestDTO {
    private Long studentId;
    private Long scheduleId;
    private String date;
    private boolean present;
}

