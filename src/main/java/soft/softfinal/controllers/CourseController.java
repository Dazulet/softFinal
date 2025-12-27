package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.CourseRequestDTO;
import soft.softfinal.dto.CourseResponseDTO;
import soft.softfinal.services.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public CourseResponseDTO create(@RequestBody CourseRequestDTO request) {
        return courseService.create(request);
    }

    @GetMapping
    public List<CourseResponseDTO> getAll() {
        return courseService.getAll();
    }
}