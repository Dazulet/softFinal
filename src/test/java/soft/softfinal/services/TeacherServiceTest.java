package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.TeacherRequestDTO;
import soft.softfinal.dto.TeacherResponseDTO;

@SpringBootTest
public class TeacherServiceTest {
    @Autowired
    private TeacherService teacherService;

    @Test
    void createTeacherTest() {
        TeacherRequestDTO request = new TeacherRequestDTO();
        request.setUserId(1L);
        request.setFacultyId(1L);
        request.setAcademicRank("Professor");

        TeacherResponseDTO response = teacherService.create(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("Professor", response.getAcademicRank());
    }
}

