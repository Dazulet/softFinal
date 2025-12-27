package soft.softfinal.services;

import soft.softfinal.dto.EnrollmentRequestDTO;
import soft.softfinal.dto.EnrollmentResponseDTO;

import java.util.List;

public interface EnrollmentService {
    EnrollmentResponseDTO enroll(EnrollmentRequestDTO request);
    List<EnrollmentResponseDTO> getAll();
    void cancelEnrollment(Long id);
}