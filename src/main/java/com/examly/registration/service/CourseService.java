package service;

import model.Course;
import java.util.List;

public interface CourseService{
    boolean addCourse(Course course);
    Course getCourseById(String CourseId);
    List<Course> getAllCourses();
    boolean updateCourse(Course course);
    boolean deleteCourse(String CourseId);
    List<Course> searchCoursesByName(String CourseName);
    List<Course> filterCoursesByDepartment(String Department);
}
