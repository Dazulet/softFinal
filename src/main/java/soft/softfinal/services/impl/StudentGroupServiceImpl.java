package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.StudentGroupRequestDTO;
import soft.softfinal.dto.StudentGroupResponseDTO;
import soft.softfinal.entity.StudentGroup;
import soft.softfinal.mappers.StudentGroupMapper;
import soft.softfinal.repositories.StudentGroupRepository;
import soft.softfinal.services.StudentGroupService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentGroupServiceImpl implements StudentGroupService {
    private final StudentGroupRepository studentGroupRepository;
    private final StudentGroupMapper studentGroupMapper;

    @Override
    public StudentGroupResponseDTO create(StudentGroupRequestDTO request) {
        StudentGroup group = studentGroupMapper.toEntity(request);
        return studentGroupMapper.toResponseDTO(studentGroupRepository.save(group));
    }

    @Override
    public List<StudentGroupResponseDTO> getAll() {
        List<StudentGroup> list = studentGroupRepository.findAll();
        List<StudentGroupResponseDTO> dtos = new ArrayList<>();
        for (StudentGroup g : list) dtos.add(studentGroupMapper.toResponseDTO(g));
        return dtos;
    }

    @Override
    public StudentGroupResponseDTO getById(Long id) {
        StudentGroup g = studentGroupRepository.findById(id).orElse(null);
        return (g != null) ? studentGroupMapper.toResponseDTO(g) : null;
    }
}