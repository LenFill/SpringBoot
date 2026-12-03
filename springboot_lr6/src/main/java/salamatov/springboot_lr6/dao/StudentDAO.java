package salamatov.springboot_lr6.dao;

import org.springframework.stereotype.Repository;
import salamatov.springboot_lr6.entity.Student;

import java.util.List;

@Repository
public interface StudentDAO {
    List<Student> getAllStudents();
    Student saveStudent(Student student);
    Student getStudent(int id);
    void deleteStudent(int id);
}
