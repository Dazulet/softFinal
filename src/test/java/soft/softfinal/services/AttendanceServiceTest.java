package soft.softfinal.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import soft.softfinal.dto.AttendanceRequestDTO;
import soft.softfinal.dto.AttendanceResponseDTO;

@SpringBootTest
public class AttendanceServiceTest {
    @Autowired
    private AttendanceService attendanceService;

    @Test
    void markAttendanceTest() {
        AttendanceRequestDTO request = new AttendanceRequestDTO();
        request.setStudentId(1L);
        request.setScheduleId(1L);
        request.setDate("2025-12-27");
        request.setPresent(true);

        AttendanceResponseDTO response = attendanceService.markAttendance(request);
        Assertions.assertNotNull(response);
        Assertions.assertTrue(response.isPresent());
    }
}

