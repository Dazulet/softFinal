package soft.softfinal.services;

import soft.softfinal.dto.GradeRequestDTO;
import soft.softfinal.dto.GradeResponseDTO;

import java.util.List;

public interface GradeService {
    GradeResponseDTO assignGrade(GradeRequestDTO request);
    List<GradeResponseDTO> getStudentGrades(Long studentId);
}
