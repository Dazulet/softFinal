package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.StudentRequestDTO;
import soft.softfinal.dto.StudentResponseDTO;
import soft.softfinal.services.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public StudentResponseDTO create(@RequestBody StudentRequestDTO request) {
        return studentService.create(request);
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_TEACHER')")
    public List<StudentResponseDTO> getAll() {
        return studentService.getAll();
    }
}
