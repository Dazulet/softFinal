package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.EnrollmentRequestDTO;
import soft.softfinal.dto.EnrollmentResponseDTO;
import soft.softfinal.entity.Enrollment;

@Mapper(componentModel = "spring", uses = {StudentMapper.class, CourseMapper.class})
public interface EnrollmentMapper {
    @Mapping(target = "student.id", source = "studentId")
    @Mapping(target = "course.id", source = "courseId")
    Enrollment toEntity(EnrollmentRequestDTO dto);

    EnrollmentResponseDTO toResponseDTO(Enrollment entity);
}