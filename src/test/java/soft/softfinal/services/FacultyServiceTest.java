package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;

import java.util.List;

@SpringBootTest
public class FacultyServiceTest {

    @Autowired
    private FacultyService facultyService;

    @Test
    void createFacultyTest() {
        FacultyRequestDTO request = new FacultyRequestDTO();
        request.setName("Law Faculty");
        request.setDescription("Study of Law and Justice");

        FacultyResponseDTO created = facultyService.create(request);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Law Faculty", created.getName());
    }

    @Test
    void getAllFacultiesTest() {
        List<FacultyResponseDTO> list = facultyService.getAll();

        Assertions.assertNotNull(list);
        Assertions.assertTrue(list.size() > 0);
    }

    @Test
    void getFacultyByIdTest() {
        FacultyResponseDTO faculty = facultyService.getById(1L);

        Assertions.assertNotNull(faculty);
        Assertions.assertEquals(1L, faculty.getId());

        FacultyResponseDTO mock = facultyService.getById(-1L);
        Assertions.assertNull(mock);
    }
}
