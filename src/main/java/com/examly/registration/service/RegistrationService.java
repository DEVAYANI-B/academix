package service;

import model.Registration;
import java.util.List;

public interface RegistrationService{
    boolean registerStudent(Registration registration);
    Registration getRegById(int RegId);
    List<Registration> getAllRegistrations();
    boolean updateRegistration(Registration registration);
    boolean deleteRegistration(int RegId);
    List<Registration> getRegistrationsByStudent(String StudentId);
    List<Registration> getRegistrationsByCourse(String CourseId);

}