package soft.softfinal.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TeacherResponseDTO {
    private Long id;
    private UserResponseDTO user;
    private String academicRank;
    private FacultyResponseDTO faculty;
}

