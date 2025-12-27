package soft.softfinal.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import soft.softfinal.entity.User;
import soft.softfinal.services.*;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final UserService userService;
    private final CourseService courseService;
    private final FacultyService facultyService;
    private final StudentGroupService studentGroupService;
    private final ScheduleService scheduleService;
    private final GradeService gradeService;

    private User getUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof User) return (User) auth.getPrincipal();
        return null;
    }

    @GetMapping("/") public String indexPage() { return "index"; }
    @GetMapping("/login") public String loginPage() { return "login"; }
    @GetMapping("/register") public String registerPage() { return "register"; }

    @GetMapping("/profile")
    @PreAuthorize("isAuthenticated()")
    public String profilePage(Model model) {
        model.addAttribute("currentUser", getUser());
        return "profile";
    }

    @GetMapping("/courses")
    public String coursesPage(Model model) {
        model.addAttribute("courses", courseService.getAll());
        return "courses";
    }

    @GetMapping("/faculties")
    public String facultiesPage(Model model) {
        model.addAttribute("faculties", facultyService.getAll());
        model.addAttribute("groups", studentGroupService.getAll());
        return "faculties";
    }

    @GetMapping("/teacher-panel")
    @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public String teacherGrading(Model model) {
        model.addAttribute("students", userService.getAllUsers());
        model.addAttribute("courses", courseService.getAll());
        return "teacher-grading";
    }

    @GetMapping("/teacher/attendance")
    @PreAuthorize("hasAuthority('ROLE_TEACHER')")
    public String teacherAttendance(Model model) {
        model.addAttribute("schedules", scheduleService.getAll());
        model.addAttribute("students", userService.getAllUsers());
        return "teacher-attendance";
    }

    @GetMapping("/my-grades")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public String myGrades(Model model) {
        model.addAttribute("grades", gradeService.getStudentGrades(3L));
        return "my-grades";
    }

    @GetMapping("/student/enroll")
    @PreAuthorize("hasAuthority('ROLE_STUDENT')")
    public String enrollPage(Model model) {
        model.addAttribute("courses", courseService.getAll());
        return "student-enroll";
    }

    @GetMapping("/my-schedule")
    @PreAuthorize("isAuthenticated()")
    public String schedulePage(Model model) {
        model.addAttribute("schedules", scheduleService.getAll());
        return "my-schedule";
    }

    @GetMapping("/admin/users")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String adminUsers(Model model) {
        model.addAttribute("allUsers", userService.getAllUsers());
        return "users";
    }
}