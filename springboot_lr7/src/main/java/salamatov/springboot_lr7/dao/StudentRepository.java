package salamatov.springboot_lr7.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import salamatov.springboot_lr7.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
