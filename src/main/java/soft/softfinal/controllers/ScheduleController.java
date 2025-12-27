package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.ScheduleRequestDTO;
import soft.softfinal.dto.ScheduleResponseDTO;
import soft.softfinal.services.ScheduleService;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
public class ScheduleController {
    private final ScheduleService scheduleService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public ScheduleResponseDTO create(@RequestBody ScheduleRequestDTO request) {
        return scheduleService.create(request);
    }

    @GetMapping
    public List<ScheduleResponseDTO> getAll() {
        return scheduleService.getAll();
    }
}
