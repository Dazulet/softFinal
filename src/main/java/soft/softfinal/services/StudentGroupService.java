package soft.softfinal.services;

import soft.softfinal.dto.StudentGroupRequestDTO;
import soft.softfinal.dto.StudentGroupResponseDTO;

import java.util.List;

public interface StudentGroupService {
    StudentGroupResponseDTO create(StudentGroupRequestDTO request);
    List<StudentGroupResponseDTO> getAll();
    StudentGroupResponseDTO getById(Long id);
}