package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.ScheduleRequestDTO;
import soft.softfinal.dto.ScheduleResponseDTO;

@SpringBootTest
public class ScheduleServiceTest {
    @Autowired
    private ScheduleService scheduleService;

    @Test
    void createScheduleTest() {
        ScheduleRequestDTO request = new ScheduleRequestDTO();
        request.setCourseId(1L);
        request.setTeacherId(1L);
        request.setGroupId(1L);
        request.setLessonDay("Monday");
        request.setLessonTime("10:00");

        ScheduleResponseDTO response = scheduleService.create(request);
        Assertions.assertNotNull(response);
        Assertions.assertEquals("Monday", response.getLessonDay());
    }
}
