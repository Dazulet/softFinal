package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import soft.softfinal.dto.StudentGroupRequestDTO;
import soft.softfinal.dto.StudentGroupResponseDTO;
import soft.softfinal.services.StudentGroupService;

import java.util.List;

@RestController
@RequestMapping("/api/groups")
@RequiredArgsConstructor
public class StudentGroupController {
    private final StudentGroupService groupService;

    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public StudentGroupResponseDTO create(@RequestBody StudentGroupRequestDTO request) {
        return groupService.create(request);
    }

    @GetMapping
    public List<StudentGroupResponseDTO> getAll() {
        return groupService.getAll();
    }
}