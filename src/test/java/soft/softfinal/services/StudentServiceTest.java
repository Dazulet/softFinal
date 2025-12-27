package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.StudentRequestDTO;
import soft.softfinal.dto.StudentResponseDTO;

@SpringBootTest
public class StudentServiceTest {
    @Autowired
    private StudentService studentService;

    @Test
    void createStudentTest() {
        StudentRequestDTO request = new StudentRequestDTO();
        request.setUserId(1L);
        request.setGroupId(1L);
        request.setStudentIdCard("ID-999");

        StudentResponseDTO response = studentService.create(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("ID-999", response.getStudentIdCard());
    }
}

