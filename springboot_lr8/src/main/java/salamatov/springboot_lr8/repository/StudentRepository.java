package salamatov.springboot_lr8.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import salamatov.springboot_lr8.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
