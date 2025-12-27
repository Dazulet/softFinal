package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.StudentGroupRequestDTO;
import soft.softfinal.dto.StudentGroupResponseDTO;
import soft.softfinal.entity.StudentGroup;

@Mapper(componentModel = "spring", uses = {FacultyMapper.class})
public interface StudentGroupMapper {
    @Mapping(target = "faculty.id", source = "facultyId")
    StudentGroup toEntity(StudentGroupRequestDTO dto);

    StudentGroupResponseDTO toResponseDTO(StudentGroup entity);
}