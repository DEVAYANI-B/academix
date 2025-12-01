package service;

import model.Student;
import java.util.List;

public interface StudentService{
    boolean addStudent(Student student);
    Student getStudentById(String StudentId);
    List<Student> getAllStudents();
    boolean updateStudent(Student student);
    boolean deleteStudent(String StudentId);

    List<Student> searchStudentsByName(String Name);
    List<Student> filterStudentsByAge(int Age);
    List<Student> sortStudentsByName();
    List<Student> sortStudentsByAge();

}