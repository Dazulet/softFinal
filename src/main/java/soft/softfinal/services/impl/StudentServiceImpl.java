package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.StudentRequestDTO;
import soft.softfinal.dto.StudentResponseDTO;
import soft.softfinal.entity.Student;
import soft.softfinal.mappers.StudentMapper;
import soft.softfinal.repositories.StudentRepository;
import soft.softfinal.services.StudentService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public StudentResponseDTO create(StudentRequestDTO request) {
        Student student = studentMapper.toEntity(request);
        return studentMapper.toResponseDTO(studentRepository.save(student));
    }

    @Override
    public List<StudentResponseDTO> getAll() {
        List<Student> students = studentRepository.findAll();
        List<StudentResponseDTO> dtos = new ArrayList<>();
        for (Student s : students) dtos.add(studentMapper.toResponseDTO(s));
        return dtos;
    }

    @Override
    public StudentResponseDTO getById(Long id) {
        Student s = studentRepository.findById(id).orElse(null);
        return (s != null) ? studentMapper.toResponseDTO(s) : null;
    }

    @Override
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }
}
