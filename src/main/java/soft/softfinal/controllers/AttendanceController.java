package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.AttendanceRequestDTO;
import soft.softfinal.dto.AttendanceResponseDTO;
import soft.softfinal.services.AttendanceService;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {
    private final AttendanceService attendanceService;

    @PostMapping("/mark")
    @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public AttendanceResponseDTO mark(@RequestBody AttendanceRequestDTO request) {
        return attendanceService.markAttendance(request);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_TEACHER')")
    public List<AttendanceResponseDTO> getAll() {
        return attendanceService.getAll();
    }
}
