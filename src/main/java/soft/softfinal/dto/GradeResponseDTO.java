package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GradeResponseDTO {
    private Long id;
    private StudentResponseDTO student;
    private CourseResponseDTO course;
    private int value;
    private String markLetter;
}

