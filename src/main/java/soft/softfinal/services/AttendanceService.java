package soft.softfinal.services;

import soft.softfinal.dto.AttendanceRequestDTO;
import soft.softfinal.dto.AttendanceResponseDTO;

import java.util.List;

public interface AttendanceService {
    AttendanceResponseDTO markAttendance(AttendanceRequestDTO request);
    List<AttendanceResponseDTO> getAll();
}