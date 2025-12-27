package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;
import soft.softfinal.entity.Faculty;

@Mapper(componentModel = "spring")
public interface FacultyMapper {
    Faculty toEntity(FacultyRequestDTO dto);
    FacultyResponseDTO toResponseDTO(Faculty entity);
}