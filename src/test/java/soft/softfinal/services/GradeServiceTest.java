package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.GradeRequestDTO;
import soft.softfinal.dto.GradeResponseDTO;

@SpringBootTest
public class GradeServiceTest {

    @Autowired
    private GradeService gradeService;

    @Test
    void assignGradeALogicTest() {
        GradeRequestDTO request = new GradeRequestDTO();
        request.setValue(95);
        request.setStudentId(1L);
        request.setCourseId(1L);

        GradeResponseDTO response = gradeService.assignGrade(request);

        Assertions.assertNotNull(response);
        Assertions.assertEquals("A", response.getMarkLetter());
    }

    @Test
    void assignGradeFLogicTest() {
        GradeRequestDTO request = new GradeRequestDTO();
        request.setValue(40);
        request.setStudentId(1L);
        request.setCourseId(1L);

        GradeResponseDTO response = gradeService.assignGrade(request);

        Assertions.assertEquals("F", response.getMarkLetter());
    }

    @Test
    void assignGradeCLogicTest() {
        GradeRequestDTO request = new GradeRequestDTO();
        request.setValue(75);
        request.setStudentId(1L);
        request.setCourseId(1L);

        GradeResponseDTO response = gradeService.assignGrade(request);

        Assertions.assertEquals("C", response.getMarkLetter());
    }
}
