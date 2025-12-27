package soft.softfinal.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import soft.softfinal.dto.GradeRequestDTO;
import soft.softfinal.dto.GradeResponseDTO;
import soft.softfinal.entity.Grade;
import soft.softfinal.mappers.GradeMapper;
import soft.softfinal.repositories.GradeRepository;
import soft.softfinal.services.GradeService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {
    private final GradeRepository gradeRepository;
    private final GradeMapper gradeMapper;

    @Override
    public GradeResponseDTO assignGrade(GradeRequestDTO request) {
        Grade grade = gradeMapper.toEntity(request);

        int val = request.getValue();
        if (val >= 90) grade.setMarkLetter("A");
        else if (val >= 80) grade.setMarkLetter("B");
        else if (val >= 70) grade.setMarkLetter("C");
        else if (val >= 60) grade.setMarkLetter("D");
        else grade.setMarkLetter("F");

        return gradeMapper.toResponseDTO(gradeRepository.save(grade));
    }

    @Override
    public List<GradeResponseDTO> getStudentGrades(Long studentId) {
        List<Grade> grades = gradeRepository.findAll();
        List<GradeResponseDTO> result = new ArrayList<>();
        for (Grade g : grades) {
            if (g.getStudent().getId().equals(studentId)) {
                result.add(gradeMapper.toResponseDTO(g));
            }
        }
        return result;
    }
}