package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.AttendanceRequestDTO;
import soft.softfinal.dto.AttendanceResponseDTO;
import soft.softfinal.entity.Attendance;

@Mapper(componentModel = "spring", uses = {StudentMapper.class, ScheduleMapper.class})
public interface AttendanceMapper {
    @Mapping(target = "student.id", source = "studentId")
    @Mapping(target = "schedule.id", source = "scheduleId")
    Attendance toEntity(AttendanceRequestDTO dto);

    AttendanceResponseDTO toResponseDTO(Attendance entity);
}

