package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import soft.softfinal.dto.CourseRequestDTO;
import soft.softfinal.dto.CourseResponseDTO;
import soft.softfinal.entity.Course;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    Course toEntity(CourseRequestDTO dto);
    CourseResponseDTO toResponseDTO(Course entity);
}