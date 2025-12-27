package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.GradeRequestDTO;
import soft.softfinal.dto.GradeResponseDTO;
import soft.softfinal.services.GradeService;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {
    private final GradeService gradeService;

    @PostMapping("/assign")
    @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public GradeResponseDTO assignGrade(@RequestBody GradeRequestDTO request) {
        return gradeService.assignGrade(request);
    }

    @GetMapping("/student/{studentId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_TEACHER', 'ROLE_STUDENT')")
    public List<GradeResponseDTO> getGrades(@PathVariable Long studentId) {
        return gradeService.getStudentGrades(studentId);
    }
}
