package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;
import soft.softfinal.services.FacultyService;

import java.util.List;

@RestController
@RequestMapping("/api/faculties")
@RequiredArgsConstructor
public class FacultyController {
    private final FacultyService facultyService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public FacultyResponseDTO create(@RequestBody FacultyRequestDTO request) {
        return facultyService.create(request);
    }

    @GetMapping
    public List<FacultyResponseDTO> getAll() {
        return facultyService.getAll();
    }
}
