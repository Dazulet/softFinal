package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.CourseRequestDTO;
import soft.softfinal.dto.CourseResponseDTO;
import soft.softfinal.entity.Course;
import soft.softfinal.mappers.CourseMapper;
import soft.softfinal.repositories.CourseRepository;
import soft.softfinal.services.CourseService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseResponseDTO create(CourseRequestDTO request) {
        return courseMapper.toResponseDTO(courseRepository.save(courseMapper.toEntity(request)));
    }

    @Override
    public List<CourseResponseDTO> getAll() {
        List<Course> list = courseRepository.findAll();
        List<CourseResponseDTO> dtos = new ArrayList<>();
        for (Course c : list) dtos.add(courseMapper.toResponseDTO(c));
        return dtos;
    }
}
