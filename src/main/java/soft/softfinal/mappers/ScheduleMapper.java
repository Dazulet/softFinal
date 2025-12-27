package soft.softfinal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import soft.softfinal.dto.ScheduleRequestDTO;
import soft.softfinal.dto.ScheduleResponseDTO;
import soft.softfinal.entity.Schedule;

@Mapper(componentModel = "spring", uses = {CourseMapper.class, TeacherMapper.class, StudentGroupMapper.class})
public interface ScheduleMapper {
    @Mapping(target = "course.id", source = "courseId")
    @Mapping(target = "teacher.id", source = "teacherId")
    @Mapping(target = "group.id", source = "groupId")
    Schedule toEntity(ScheduleRequestDTO dto);

    ScheduleResponseDTO toResponseDTO(Schedule entity);
}