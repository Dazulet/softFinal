package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.ScheduleRequestDTO;
import soft.softfinal.dto.ScheduleResponseDTO;
import soft.softfinal.entity.Schedule;
import soft.softfinal.mappers.ScheduleMapper;
import soft.softfinal.repositories.ScheduleRepository;
import soft.softfinal.services.ScheduleService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {
    private final ScheduleRepository scheduleRepository;
    private final ScheduleMapper scheduleMapper;

    @Override
    public ScheduleResponseDTO create(ScheduleRequestDTO request) {
        Schedule schedule = scheduleMapper.toEntity(request);
        return scheduleMapper.toResponseDTO(scheduleRepository.save(schedule));
    }

    @Override
    public List<ScheduleResponseDTO> getAll() {
        List<Schedule> list = scheduleRepository.findAll();
        List<ScheduleResponseDTO> dtos = new ArrayList<>();
        for (Schedule s : list) dtos.add(scheduleMapper.toResponseDTO(s));
        return dtos;
    }

    @Override
    public ScheduleResponseDTO update(Long id, ScheduleRequestDTO request) {
        Schedule existing = scheduleRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setLessonDay(request.getLessonDay());
            existing.setLessonTime(request.getLessonTime());
            existing.setRoom(request.getRoom());
            return scheduleMapper.toResponseDTO(scheduleRepository.save(existing));
        }
        return null;
    }
}