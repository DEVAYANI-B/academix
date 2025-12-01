package repository;

import model.Course;

import util.DBConnection;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class CourseRepositoryImpl implements CourseRepository{

@Override
public boolean addCourse(Course course){
    String sql="INSERT INTO courses(CourseId,CourseName,Department) VALUES(?,?,?)";

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ps.setString(1,course.getCourseId());
        ps.setString(2,course.getCourseName());
        ps.setString(3,course.getDepartment());

        return ps.executeUpdate() >0;

    }
    catch(SQLException e){
        e.printStackTrace();
        return false;
    }

}
@Override
public Course getCourseById(String CourseId){
  String sql="SELECT * FROM courses WHERE CourseId=?";
//   Course course=null;
   
  try(Connection con=DBConnection.getConnection();
  PreparedStatement ps=con.prepareStatement(sql)){
    ps.setString(1,CourseId);
    ResultSet rs=ps.executeQuery();

    while(rs.next()){
        return new Course(
            rs.getString("CourseId"),
            rs.getString("CourseName"),
            rs.getString("Department")

        );
    }
  }
  catch(SQLException e){
    e.printStackTrace();
    
  }
  return null;
  

}

@Override
public List<Course> getAllCourses(){
    String sql="SELECT * FROM courses";
    ArrayList<Course> courses=new ArrayList<>();

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ResultSet rs=ps.executeQuery();
        while(rs.next()){
            Course course=new Course(
                rs.getString("CourseId"), 
                rs.getString("CourseName"),
                rs.getString("Department")
            );
            courses.add(course);
        
        }
    }
    catch(SQLException e){
            e.printStackTrace();

        }
        return courses; 
}

@Override
public boolean updateCourse(Course course){

String sql="UPDATE courses SET CourseName=?,Department=? WHERE CourseId=?) ";

try(Connection con = DBConnection.getConnection();
PreparedStatement ps=con.prepareStatement(sql)){
  ps.setString(1,course.getCourseId());
  ps.setString(2,course.getCourseName());
  ps.setString(3,course.getDepartment());
   
  return ps.executeUpdate() >0;
}
catch(SQLException e){
    e.printStackTrace();
    return false;
}

}

@Override
public boolean deleteCourse(String CourseId){
    String sql="DELETE FROM courses WHERE CourseId=?";
    
   try(Connection con=DBConnection.getConnection();
   PreparedStatement ps=con.prepareStatement(sql)){
    ps.setString(1,CourseId);
    return ps.executeUpdate()>0;
   }
   catch(SQLException e){
    e.printStackTrace();
    return false;
   }
}



}