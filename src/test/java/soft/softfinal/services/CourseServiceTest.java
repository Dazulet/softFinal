package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.CourseRequestDTO;
import soft.softfinal.dto.CourseResponseDTO;

@SpringBootTest
public class CourseServiceTest {
    @Autowired
    private CourseService courseService;

    @Test
    void createCourseTest() {
        CourseRequestDTO request = new CourseRequestDTO();
        request.setName("Java Spring");
        request.setCredits(6);
        CourseResponseDTO response = courseService.create(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("Java Spring", response.getName());
    }

    @Test
    void getAllCoursesTest() {
        Assertions.assertNotNull(courseService.getAll());
    }
}
