package repository;

import model.Student;
import java.util.List;

public interface StudentRepository{
    boolean addStudent(Student student);
    Student getStudentById(String StudentId);
    List<Student> getAllStudents();
    boolean updateStudent(Student Student);
    boolean deleteStudent(String StudentId);
    
}