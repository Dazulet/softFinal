package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.TeacherRequestDTO;
import soft.softfinal.dto.TeacherResponseDTO;
import soft.softfinal.entity.Teacher;

@Mapper(componentModel = "spring", uses = {UserMapper.class, FacultyMapper.class})
public interface TeacherMapper {
    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "faculty.id", source = "facultyId")
    Teacher toEntity(TeacherRequestDTO dto);

    TeacherResponseDTO toResponseDTO(Teacher entity);
}