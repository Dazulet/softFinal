package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.GradeRequestDTO;
import soft.softfinal.dto.GradeResponseDTO;
import soft.softfinal.entity.Grade;

@Mapper(componentModel = "spring", uses = {StudentMapper.class, CourseMapper.class})
public interface GradeMapper {
    @Mapping(target = "student.id", source = "studentId")
    @Mapping(target = "course.id", source = "courseId")
    Grade toEntity(GradeRequestDTO dto);

    GradeResponseDTO toResponseDTO(Grade entity);
}