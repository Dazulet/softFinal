package soft.softfinal.services;

import soft.softfinal.dto.ScheduleRequestDTO;
import soft.softfinal.dto.ScheduleResponseDTO;

import java.util.List;

public interface ScheduleService {
    ScheduleResponseDTO create(ScheduleRequestDTO request);
    List<ScheduleResponseDTO> getAll();
    ScheduleResponseDTO update(Long id, ScheduleRequestDTO request);
}