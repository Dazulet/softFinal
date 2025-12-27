package soft.softfinal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import soft.softfinal.entity.Grade;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {
}
