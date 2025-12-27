package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.TeacherRequestDTO;
import soft.softfinal.dto.TeacherResponseDTO;
import soft.softfinal.entity.Teacher;
import soft.softfinal.mappers.TeacherMapper;
import soft.softfinal.repositories.TeacherRepository;
import soft.softfinal.services.TeacherService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    @Override
    public TeacherResponseDTO create(TeacherRequestDTO request) {
        Teacher teacher = teacherMapper.toEntity(request);
        return teacherMapper.toResponseDTO(teacherRepository.save(teacher));
    }

    @Override
    public List<TeacherResponseDTO> getAll() {
        List<Teacher> list = teacherRepository.findAll();
        List<TeacherResponseDTO> dtos = new ArrayList<>();
        for (Teacher t : list) dtos.add(teacherMapper.toResponseDTO(t));
        return dtos;
    }

    @Override
    public TeacherResponseDTO update(Long id, TeacherRequestDTO request) {
        Teacher teacher = teacherRepository.findById(id).orElse(null);
        if (teacher != null) {
            teacher.setAcademicRank(request.getAcademicRank());
            return teacherMapper.toResponseDTO(teacherRepository.save(teacher));
        }
        return null;
    }
}