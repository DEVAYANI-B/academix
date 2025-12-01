package model;

public class Registration{
    private int RegId;
    private String StudentId;
    private String CourseId;



public Registration(){

}
public Registration(int RegId,String StudentId,String CourseId){
    this.RegId=RegId;
    this.StudentId=StudentId;
    this.CourseId=CourseId;
}
public Registration(String StudentId,String CourseId){
    this.StudentId=StudentId;
    this.CourseId=CourseId;
}

public int getRegId(){
    return RegId;
}
public void setRegId(int RegId){
    this.RegId=RegId;
}
public String getStudentId(){
    return StudentId;
}
public void setStudentId(String StudentId){
    this.StudentId=StudentId;
}
public String getCourseId(){
    return CourseId;
}
public void setCourseId(String CourseId){
    this.CourseId=CourseId;
}

@Override
public String toString(){
    return "Registration id:"+RegId+", Student id: "+StudentId+", Course id: "+CourseId;
}
}