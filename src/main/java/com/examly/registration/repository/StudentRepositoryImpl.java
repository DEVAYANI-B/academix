package repository;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class StudentRepositoryImpl implements StudentRepository{

@Override
public boolean addStudent(Student student){
    String sql="INSERT INTO students(StudentId,Name,Email,Age) VALUES (?,?,?,?)";
    
    try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,student.getStudentId());
            ps.setString(2,student.getName());
            ps.setString(3,student.getEmail());
            ps.setInt(4,student.getAge());

            return ps.executeUpdate()>0;
        }
        catch(SQLException e){
            e.printStackTrace();
            return false;

        }


}

@Override
public Student getStudentById(String id){
    String sql="SELECT * FROM students WHERE StudentId=?";
    Student student=null;

    try(Connection con=DBConnection.getConnection();
        PreparedStatement ps=con.prepareStatement(sql)){
            ps.setString(1,id);
            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                student=new Student(
                    rs.getString("StudentId"),
                    rs.getString("Name"),
                    rs.getString("Email"),
                    rs.getInt("Age")

                );

            }
        }
            catch(SQLException e){
                e.printStackTrace();

            }
            return student;  
}

@Override
public List<Student> getAllStudents(){
    List<Student> students=new ArrayList<>();
    String sql="SELECT * FROM students";
    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql);
    ResultSet rs=ps.executeQuery()){
        while(rs.next()){
            Student student=new Student(
            rs.getString("StudentId"),
            rs.getString("Name"),
            rs.getString("Email"),
            rs.getInt("Age") );

            students.add(student);
        }
        
    }
    catch(SQLException e){
        e.printStackTrace();

    }
    return students;
}

@Override
public boolean updateStudent(Student student){
   String sql="UPDATE students SET Name=?,Email=?,Age=? WHERE StudentId=?";

   try(Connection con=DBConnection.getConnection();
   PreparedStatement ps=con.prepareStatement(sql)){
    ps.setString(1,student.getName());
    ps.setString(2,student.getEmail());
    ps.setInt(3,student.getAge());
    ps.setString(4,student.getStudentId());

    return ps.executeUpdate()>0;

   }
   catch(SQLException e){
    e.printStackTrace();
    return false;
   }
}
@Override
public boolean deleteStudent(String id){
    String sql="DELETE FROM students WHERE StudentId=?";

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ps.setString(1,id);
        return ps.executeUpdate()>0;
    }
    catch(SQLException e){
        e.printStackTrace();
        return false;
    }
}

}
