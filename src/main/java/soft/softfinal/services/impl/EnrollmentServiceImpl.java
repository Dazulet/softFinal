package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.EnrollmentRequestDTO;
import soft.softfinal.dto.EnrollmentResponseDTO;
import soft.softfinal.entity.Enrollment;
import soft.softfinal.mappers.EnrollmentMapper;
import soft.softfinal.repositories.EnrollmentRepository;
import soft.softfinal.services.EnrollmentService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;

    @Override
    public EnrollmentResponseDTO enroll(EnrollmentRequestDTO request) {
        Enrollment enrollment = enrollmentMapper.toEntity(request);
        return enrollmentMapper.toResponseDTO(enrollmentRepository.save(enrollment));
    }

    @Override
    public List<EnrollmentResponseDTO> getAll() {
        List<Enrollment> list = enrollmentRepository.findAll();
        List<EnrollmentResponseDTO> dtos = new ArrayList<>();
        for (Enrollment e : list) dtos.add(enrollmentMapper.toResponseDTO(e));
        return dtos;
    }

    @Override
    public void cancelEnrollment(Long id) {
        enrollmentRepository.deleteById(id);
    }
}
