package service;

import model.Course;
import repository.CourseRepository;

import java.util.List;
import java.util.ArrayList;

public class CourseServiceImpl implements CourseService{
    private CourseRepository courserepo;

    public CourseServiceImpl(CourseRepository courserepo){
        this.courserepo=courserepo;
    }
    @Override
    public boolean addCourse(Course course){
        return courserepo.addCourse(course);
    }
    @Override
    public Course getCourseById(String CourseId){
        return courserepo.getCourseById(CourseId);
    }
    @Override
    public List<Course> getAllCourses(){
        return courserepo.getAllCourses();
    }
    @Override
    public boolean updateCourse(Course course){
        return courserepo.updateCourse(course);
    }
    @Override
    public boolean deleteCourse(String CourseId){
        return courserepo.deleteCourse(CourseId);
    }
    @Override
    public List<Course> searchCoursesByName(String CourseName){
        List<Course> all=courserepo.getAllCourses();
        List<Course> result=new ArrayList<>();

        for(Course c: all){
            if(c.getCourseName().toLowerCase().contains(CourseName.toLowerCase())){
                result.add(c);
            }
        }
        return result;
    }
    @Override
    public List<Course> filterCoursesByDepartment(String Department){
        List<Course> all=courserepo.getAllCourses();
        List<Course> result=new ArrayList<>();
        for(Course c: all){
            if(c.getDepartment().toLowerCase().contains(Department.toLowerCase())){
                result.add(c);
            }
        }
        return result;
    }
}