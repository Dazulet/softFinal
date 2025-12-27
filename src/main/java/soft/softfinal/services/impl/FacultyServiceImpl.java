package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;
import soft.softfinal.entity.Faculty;
import soft.softfinal.mappers.FacultyMapper;
import soft.softfinal.repositories.FacultyRepository;
import soft.softfinal.services.FacultyService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacultyServiceImpl implements FacultyService {
    private final FacultyRepository facultyRepository;
    private final FacultyMapper facultyMapper;

    @Override
    public FacultyResponseDTO create(FacultyRequestDTO request) {
        Faculty faculty = facultyMapper.toEntity(request);
        return facultyMapper.toResponseDTO(facultyRepository.save(faculty));
    }

    @Override
    public List<FacultyResponseDTO> getAll() {
        List<Faculty> list = facultyRepository.findAll();
        List<FacultyResponseDTO> dtos = new ArrayList<>();
        for (Faculty f : list) dtos.add(facultyMapper.toResponseDTO(f));
        return dtos;
    }

    @Override
    public FacultyResponseDTO getById(Long id) {
        Faculty faculty = facultyRepository.findById(id).orElse(null);
        return (faculty != null) ? facultyMapper.toResponseDTO(faculty) : null;
    }

    @Override
    public FacultyResponseDTO update(Long id, FacultyRequestDTO request) {
        Faculty existing = facultyRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(request.getName());
            existing.setDescription(request.getDescription());
            return facultyMapper.toResponseDTO(facultyRepository.save(existing));
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        facultyRepository.deleteById(id);
    }
}
