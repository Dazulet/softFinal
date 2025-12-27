package soft.softfinal.services;

import soft.softfinal.dto.StudentRequestDTO;
import soft.softfinal.dto.StudentResponseDTO;

import java.util.List;

public interface StudentService {
    StudentResponseDTO create(StudentRequestDTO request);
    List<StudentResponseDTO> getAll();
    StudentResponseDTO getById(Long id);
    void delete(Long id);
}

