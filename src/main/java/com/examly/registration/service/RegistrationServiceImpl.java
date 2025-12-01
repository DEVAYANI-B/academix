package service;

import model.Registration;
import repository.RegistrationRepository;

import java.util.List;


public class RegistrationServiceImpl implements RegistrationService{
    private RegistrationRepository regrepo;

    public RegistrationServiceImpl(RegistrationRepository regrepo){
        this.regrepo=regrepo;
    }

@Override
public boolean registerStudent(Registration registration){
    return regrepo.registerStudent(registration);
}
@Override
public Registration getRegById(int RegId){
    return regrepo.getRegById(RegId);
}
@Override
public List<Registration> getAllRegistrations(){
    return regrepo.getAllRegistrations();
}
@Override
public boolean updateRegistration(Registration registration){
    return regrepo.updateRegistration(registration);
}
@Override
public boolean deleteRegistration(int RegId){
    return regrepo.deleteRegistration(RegId);
}
@Override
public List<Registration> getRegistrationsByStudent(String StudentId){
    return regrepo.getRegistrationsByStudent(StudentId);
}
@Override
public List<Registration> getRegistrationsByCourse(String CourseId){
    return regrepo.getRegistrationsByCourse(CourseId);
}
} 