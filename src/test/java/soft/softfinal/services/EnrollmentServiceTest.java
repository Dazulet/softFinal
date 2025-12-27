package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.EnrollmentRequestDTO;
import soft.softfinal.dto.EnrollmentResponseDTO;

@SpringBootTest
public class EnrollmentServiceTest {
    @Autowired
    private EnrollmentService enrollmentService;

    @Test
    void enrollStudentTest() {
        EnrollmentRequestDTO request = new EnrollmentRequestDTO();
        request.setStudentId(1L);
        request.setCourseId(1L);
        request.setEnrollmentDate("2025-09-01");

        EnrollmentResponseDTO response = enrollmentService.enroll(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals(1L, response.getStudent().getId());
    }
}
