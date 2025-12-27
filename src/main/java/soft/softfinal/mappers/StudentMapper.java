package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.StudentRequestDTO;
import soft.softfinal.dto.StudentResponseDTO;
import soft.softfinal.entity.Student;

@Mapper(componentModel = "spring", uses = {UserMapper.class, StudentGroupMapper.class})
public interface StudentMapper {
    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "group.id", source = "groupId")
    Student toEntity(StudentRequestDTO dto);

    StudentResponseDTO toResponseDTO(Student entity);
}