package service;

import model.Student;
import repository.StudentRepository;

import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentServiceImpl implements StudentService{
    private StudentRepository studentrepo;

public StudentServiceImpl(StudentRepository studentrepo){
    this.studentrepo=studentrepo;
}

@Override
public boolean addStudent(Student student){
    return studentrepo.addStudent(student);
}
@Override
public Student getStudentById(String StudentId){
    return studentrepo.getStudentById(StudentId);
}
@Override
public List<Student> getAllStudents(){
    return studentrepo.getAllStudents();
}
@Override
public boolean updateStudent(Student student){
    return studentrepo.updateStudent(student);
}
@Override
public boolean deleteStudent(String StudentId){
    return studentrepo.deleteStudent(StudentId);
}
@Override
public List<Student> searchStudentsByName(String Name){
    List<Student> all=studentrepo.getAllStudents();
    List<Student> result=new ArrayList<>();

    for(Student s: all){
        if(s.getName().toLowerCase().contains(Name.toLowerCase())){
            result.add(s);
        }
    }
    return result;
}
@Override
public List<Student> filterStudentsByAge(int Age){
    List<Student> all=studentrepo.getAllStudents();
    List<Student> result=new ArrayList<>();

    for(Student s: all){
        if(s.getAge()==Age){
            result.add(s);
        }
    }
    return result;
}
@Override
public List<Student> sortStudentsByName(){
    List<Student> all=studentrepo.getAllStudents();
    all.sort(Comparator.comparing(Student::getName));
    return all;
}

@Override 
public List<Student> sortStudentsByAge(){
    List<Student> all=studentrepo.getAllStudents();
    all.sort(Comparator.comparingInt(Student::getAge));
    return all;
}
}