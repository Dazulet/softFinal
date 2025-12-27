package soft.softfinal.services;

import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;

import java.util.List;

public interface FacultyService {
    FacultyResponseDTO create(FacultyRequestDTO request);
    List<FacultyResponseDTO> getAll();
    FacultyResponseDTO getById(Long id);
    FacultyResponseDTO update(Long id, FacultyRequestDTO request);
    void delete(Long id);
}
