package repository;

import model.Registration;

import util.DBConnection;

import java.util.List;
import java.sql.*;
import java.util.ArrayList;

public class RegistrationRepositoryImpl implements RegistrationRepository{

@Override
public boolean registerStudent(Registration registration){

  String sql="INSERT INTO registrations(RegId,StudentId,CourseId) VALUES(?,?,?)";

  try(Connection con=DBConnection.getConnection();
  PreparedStatement ps=con.prepareStatement(sql)){
     ps.setInt(1,registration.getRegId());
     ps.setString(2,registration.getStudentId());
     ps.setString(3,registration.getCourseId());

     return ps.executeUpdate()>0;
  }
  catch(SQLException e){
    e.printStackTrace();
    return false;
  }
}

@Override
public Registration getRegById(int RegId){
String sql="SELECT * FROM registrations WHERE RegId=?";

try(Connection con=DBConnection.getConnection();
PreparedStatement ps=con.prepareStatement(sql)){
    ps.setInt(1,RegId);
    ResultSet rs=ps.executeQuery();

    while(rs.next()){
        return new Registration(
            rs.getInt("RegId"),
            rs.getString("StudentId"),
            rs.getString("CourseId")

        );

    }

}
catch(SQLException e){
    e.printStackTrace();
}
return null;
}

@Override
public List<Registration> getAllRegistrations(){
    String sql="SELECT * FROM registrations";
    ArrayList<Registration> registrations=new ArrayList<>();

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            Registration reg=new Registration(
                rs.getInt("RegId"),
                rs.getString("StudentId"),
                rs.getString("CourseId")
            );
            registrations.add(reg);
        }
        
    }
    catch(SQLException e){
        e.printStackTrace();

    }
    return registrations;
}

@Override
public boolean updateRegistration(Registration registration){
    String sql="UPDATE registrations SET StudentId=?,CourseId=? WHERE RegId=?";
    
    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
    ps.setInt(1,registration.getRegId());
    ps.setString(2,registration.getStudentId());
    ps.setString(3,registration.getCourseId());
    
    return ps.executeUpdate()>0;
    }
    catch(SQLException e){
        e.printStackTrace();
        return false;
    }

}

@Override
public boolean deleteRegistration(int RegId){
  String sql="DELETE FROM registrations WHERE RegId=?";

  try(Connection con=DBConnection.getConnection();
  PreparedStatement ps=con.prepareStatement(sql)){
    ps.setInt(1,RegId);
    return ps.executeUpdate()>0;   
  }
  catch(SQLException e){
    e.printStackTrace();
    return false;
  }
}

@Override
public List<Registration> getRegistrationsByStudent(String StudentId){
    String sql="SELECT * FROM registrations WHERE StudentId=?";
    ArrayList<Registration> regsbystudent= new ArrayList<>();

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ps.setString(1,StudentId);
        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            Registration reg=new Registration(
                rs.getInt("RegId"),
                rs.getString("StudentId"),
                rs.getString("CourseId")

            );
            regsbystudent.add(reg);

        }
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    return regsbystudent;

}

@Override
public List<Registration> getRegistrationsByCourse(String CourseId){
    String sql="SELECT * FROM registrations WHERE CourseId=?";
    ArrayList<Registration> regsbycourse=new ArrayList<>();

    try(Connection con=DBConnection.getConnection();
    PreparedStatement ps=con.prepareStatement(sql)){
        ps.setString(1,CourseId);
        ResultSet rs=ps.executeQuery();

        while(rs.next()){
            regsbycourse.add(new Registration(
                rs.getInt("RegId"),
                rs.getString("StudentId"),
                rs.getString("CourseId")
            ));
        }
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    return regsbycourse;

}


}