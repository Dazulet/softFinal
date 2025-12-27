package soft.softfinal.services;

import soft.softfinal.dto.TeacherRequestDTO;
import soft.softfinal.dto.TeacherResponseDTO;

import java.util.List;

public interface TeacherService {
    TeacherResponseDTO create(TeacherRequestDTO request);
    List<TeacherResponseDTO> getAll();
    TeacherResponseDTO update(Long id, TeacherRequestDTO request);
}