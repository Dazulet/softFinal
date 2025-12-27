package soft.softfinal.mappers;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.FacultyRequestDTO;
import soft.softfinal.dto.FacultyResponseDTO;
import soft.softfinal.entity.Faculty;

@SpringBootTest
public class FacultyMapperTest {

    @Autowired
    private FacultyMapper facultyMapper;

    @Test
    void convertEntityToResponseDtoTest() {
        Faculty faculty = new Faculty();
        faculty.setId(1L);
        faculty.setName("FIT");
        faculty.setDescription("Faculty of IT");

        FacultyResponseDTO responseDTO = facultyMapper.toResponseDTO(faculty);

        Assertions.assertNotNull(responseDTO);
        Assertions.assertEquals(faculty.getId(), responseDTO.getId());
        Assertions.assertEquals(faculty.getName(), responseDTO.getName());
        Assertions.assertEquals(faculty.getDescription(), responseDTO.getDescription());
    }

    @Test
    void convertRequestDtoToEntityTest() {
        FacultyRequestDTO requestDTO = new FacultyRequestDTO();
        requestDTO.setName("Economy");
        requestDTO.setDescription("Description");

        Faculty faculty = facultyMapper.toEntity(requestDTO);

        Assertions.assertNotNull(faculty);
        Assertions.assertEquals(requestDTO.getName(), faculty.getName());
        Assertions.assertEquals(requestDTO.getDescription(), faculty.getDescription());
    }
}
