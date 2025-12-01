package model;

public class Student{
    private String StudentId;
    private String Name;
    private String Email;
    private int Age;

    public Student(){

    }

    public Student(String StudentId,String Name,String Email,int Age){
        this.StudentId=StudentId;
        this.Name=Name;
        this.Email=Email;
        this.Age=Age;

    }

    public String getStudentId(){
        return StudentId;
    }
    public void setStudentId(String StudentId){
        this.StudentId=StudentId;
    }
    public String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name=Name;
    }
    public String getEmail(){
        return Email;
    }
    public void setEmail(String Email){
        this.Email=Email;
    }
    public int getAge(){
        return Age;
    }
    public void setAge(int Age){
        this.Age=Age;
    }

    @Override
    public String toString(){
        return StudentId+" "+Name+" "+Email+" "+Age;
    }


}