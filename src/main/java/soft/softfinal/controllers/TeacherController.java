package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.TeacherRequestDTO;
import soft.softfinal.dto.TeacherResponseDTO;
import soft.softfinal.services.TeacherService;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {
    private final TeacherService teacherService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public TeacherResponseDTO create(@RequestBody TeacherRequestDTO request) {
        return teacherService.create(request);
    }

    @GetMapping
    public List<TeacherResponseDTO> getAll() {
        return teacherService.getAll();
    }
}