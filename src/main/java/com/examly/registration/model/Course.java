package model;

public class Course{
    private String CourseId;
    private String CourseName;
    private String Department;

    public Course(){

    }
    public Course(String CourseId,String CourseName,String Department){
        this.CourseId=CourseId;
        this.CourseName=CourseName;
        this.Department=Department;
    }

    public String getCourseId(){
        return CourseId;
    }
    public void setCourseId(String CourseId){
        this.CourseId=CourseId;
    }
    public String getCourseName(){
        return CourseName;
    }
    public void setCourseName(String CourseName){
        this.CourseName=CourseName;
    }
    public String getDepartment(){
        return Department;
    }
    public void setDepartment(String Department){
        this.Department=Department;
    }

    @Override
    public String toString(){
        return CourseId+" "+CourseName+" "+Department;
    }
}