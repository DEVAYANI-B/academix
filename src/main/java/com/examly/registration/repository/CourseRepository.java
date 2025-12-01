package repository;

import model.Course;
import java.util.List;


public interface CourseRepository{
    
    boolean addCourse(Course course);
    Course getCourseById(String CourseId);
    List<Course> getAllCourses();
    boolean updateCourse(Course course);
    boolean deleteCourse(String CourseId);

}