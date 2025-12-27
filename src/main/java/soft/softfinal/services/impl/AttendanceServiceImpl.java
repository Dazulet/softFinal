package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.AttendanceRequestDTO;
import soft.softfinal.dto.AttendanceResponseDTO;
import soft.softfinal.entity.Attendance;
import soft.softfinal.mappers.AttendanceMapper;
import soft.softfinal.repositories.AttendanceRepository;
import soft.softfinal.services.AttendanceService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;

    @Override
    public AttendanceResponseDTO markAttendance(AttendanceRequestDTO request) {
        Attendance attendance = attendanceMapper.toEntity(request);
        return attendanceMapper.toResponseDTO(attendanceRepository.save(attendance));
    }

    @Override
    public List<AttendanceResponseDTO> getAll() {
        List<Attendance> list = attendanceRepository.findAll();
        List<AttendanceResponseDTO> dtos = new ArrayList<>();
        for (Attendance a : list) dtos.add(attendanceMapper.toResponseDTO(a));
        return dtos;
    }
}