package soft.softfinal.services;

import soft.softfinal.dto.CourseRequestDTO;
import soft.softfinal.dto.CourseResponseDTO;

import java.util.List;

public interface CourseService {
    CourseResponseDTO create(CourseRequestDTO request);
    List<CourseResponseDTO> getAll();
}