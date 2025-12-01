import model.*;
import repository.*;
import service.*;

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        StudentRepository studentrepo=new StudentRepositoryImpl();
        CourseRepository courserepo=new CourseRepositoryImpl();
        RegistrationRepository regrepo=new RegistrationRepositoryImpl();

        StudentService studentservice=new StudentServiceImpl(studentrepo);
        CourseService courseservice=new CourseServiceImpl(courserepo);
        RegistrationService regservice=new RegistrationServiceImpl(regrepo);

        while(true){
            System.out.println("\n=====MAIN MENU=====");
            System.out.println("1.Student Menu");
            System.out.println("2.Course Menu");
            System.out.println("3.Registration Menu");
            System.out.println("4.Exit");
            System.out.print("Enter choice: ");

            int choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1: StudentMenu(studentservice,sc);break;
                case 2: CourseMenu(courseservice,sc);break;
                case 3: RegistrationMenu(regservice,sc);break;
                case 4:System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }

    public static void StudentMenu(StudentService service,Scanner sc){
       while(true){
        System.out.println("---STUDENT MENU---");
        System.out.println("1.Add Student");
        System.out.println("2.View Student By ID");
        System.out.println("3.View all Students");
        System.out.println("4.Update Student");
        System.out.println("5.Delete Student");
        System.out.println("6.Search Student By Name");
        System.out.println("7.Filter Students By Age");
        System.out.println("8.Sort Students By Name");
        System.out.println("9.Sort Students By Age");
        System.out.println("10.Back to Main Menu");
        System.out.print("Enter Choice: ");

        int ch=sc.nextInt();
        sc.nextLine();

        if(ch==10)return;

        switch(ch){
            case 1:
                System.out.print("Student ID: ");
                String sid= sc.nextLine();
                System.out.print("Name: ");
                String name=sc.nextLine();
                System.out.print("Email: ");
                String email=sc.nextLine();
                System.out.print("Age: ");
                int age=sc.nextInt(); sc.nextLine();

                Student s=new Student(sid,name,email,age);
                System.out.println(service.addStudent(s) ? "Added" : "Failed to add student");
                break;
            case 2:
                System.out.print("Student ID: ");
                Student st=service.getStudentById(sc.nextLine());
                System.out.println(st!=null ? st.getStudentId()+ "|"+st.getName() : "Not Found");
                break;
            case 3:
                for(Student x: service.getAllStudents())
                    System.out.println(x.getStudentId()+"|"+x.getName());
                break;
            case 4:
                System.out.print("Student ID to update: ");
                String usid=sc.nextLine();
                System.out.print("New Name: ");
                String nname=sc.nextLine();
                System.out.print("New Email: ");
                String nemail=sc.nextLine();
                System.out.print("New Age: ");
                int nage=sc.nextInt();
                sc.nextLine();

                Student updated=new Student(usid,nname,nemail,nage);
                System.out.println(service.updateStudent(updated)? "Updated": "Failed");
                break;
            case 5:
                System.out.print("Student ID to delete: ");
                System.out.println(service.deleteStudent(sc.nextLine()) ? "Deleted":"Failed");
                break;
            case 6:
                System.out.print("Enter Name: ");
                service.searchStudentsByName(sc.nextLine())
                         .forEach(x->System.out.println(x.getStudentId()+"|"+x.getName()));
                break;
            case 7:
                System.out.print("Enter Age: ");
                service.filterStudentsByAge(sc.nextInt())
                         .forEach(x->System.out.println(x.getStudentId()+"|"+x.getName()));
                sc.nextLine();
                break;
            case 8:
                service.sortStudentsByName()
                          .forEach(x->System.out.println(x.getStudentId()+"|"+x.getName()));
                break;
            case 9:
                service.sortStudentsByAge()
                          .forEach(x->System.out.println(x.getStudentId()+"|"+x.getName()));
                break;
            default:
                System.out.println("Invalid Option!");

                
        }
       }
        }
    public static void CourseMenu(CourseService service,Scanner sc){
       while(true){
        System.out.println("---COURSE MENU---");
        System.out.println("1.Add Course");
        System.out.println("2.View Course By ID");
        System.out.println("3.View all Courses");
        System.out.println("4.Update Course");
        System.out.println("5.Delete Course");
        System.out.println("6.Search Courses By Name");
        System.out.println("7.Filter Courses By Department");
        System.out.println("8.Back to Main Menu");
        System.out.print("Enter Choice: ");

        int ch=sc.nextInt();
        sc.nextLine();
        if(ch==8)return;


        switch(ch){
            case 1:
                System.out.print("Course ID: ");
                String cid= sc.nextLine();
                System.out.print("Course Name: ");
                String coursename=sc.nextLine();
                System.out.print("Department: ");
                String department=sc.nextLine();
                

                Course c=new Course(cid,coursename,department);
                System.out.println(service.addCourse(c) ? "Added" : "Failed");
                break;
            case 2:
                System.out.print("Course ID: ");
                Course co=service.getCourseById(sc.nextLine());
                System.out.println(co!=null ? co.getCourseId()+ "|"+co.getCourseName() : "Not Found");
                break;
            case 3:
                for(Course x: service.getAllCourses())
                    System.out.println(x.getCourseId()+"|"+x.getCourseName());
                break;
            case 4:
                System.out.print("Course ID to update: ");
                String ucid=sc.nextLine();
                System.out.print("New Course Name: ");
                String ncoursename=sc.nextLine();
                System.out.print("New Department: ");
                String ndepartment=sc.nextLine();
                

                Course updated= new Course(ucid,ncoursename,ndepartment);
                System.out.println(service.updateCourse(updated)? "Updated": "Failed");
                break;
            case 5:
                System.out.print("Course ID to delete: ");
                System.out.println(service.deleteCourse(sc.nextLine()) ? "Deleted":"Failed");
                break;
            case 6:
                System.out.print("Enter CourseName: ");
                service.searchCoursesByName(sc.nextLine())
                         .forEach(x->System.out.println(x.getCourseId()+"|"+x.getCourseName()));
                break;
            case 7:
                System.out.print("Enter Department: ");
                service.filterCoursesByDepartment(sc.nextLine())
                         .forEach(x->System.out.println(x.getCourseId()+"|"+x.getCourseName()));
                break;
            default:
                System.out.println("Invalid Option!");

        }}}
    public static void RegistrationMenu(RegistrationService service,Scanner sc){
        while(true){
        System.out.println("---REGISTRATION MENU---");
        System.out.println("1.Register Student");
        System.out.println("2.View Registration By ID");
        System.out.println("3.View all Registrations");
        System.out.println("4.Update Registration");
        System.out.println("5.Delete Registration");
        System.out.println("6.View Registrations By Student");
        System.out.println("7.View Registrations By Course");
        System.out.println("8.Back to Main Menu");
        System.out.print("Enter Choice: ");

        int ch=sc.nextInt();
        sc.nextLine();
        if(ch==8)return;


        switch(ch){
            case 1:
                System.out.print("Reg ID: ");
                int rid= sc.nextInt();
                sc.nextLine();
                System.out.print("StudentId: ");
                String stid=sc.nextLine();
                System.out.print("CourseId: ");
                String couid=sc.nextLine();
                

                Registration r=new Registration(rid,stid,couid);
                System.out.println(service.registerStudent(r) ? "Registered" : "Failed");
                break;
            case 2:
                System.out.print("Reg ID: ");
                Registration re=service.getRegById(sc.nextInt());
                System.out.println(re!=null ? re.getRegId()+ "|"+re.getStudentId()+ "|"+re.getCourseId() : "Not Found");
                break;
            case 3:
                for(Registration x: service.getAllRegistrations())
                    System.out.print(x.getRegId()+"|"+x.getStudentId()+"|"+x.getCourseId());
                break;
            case 4:
                System.out.print("Reg ID to update: ");
                int urid=sc.nextInt();
                sc.nextLine();
                System.out.print("New Student ID: ");
                String nstudentid=sc.nextLine();
                System.out.print("New Course ID: ");
                String ncourseid=sc.nextLine();
                

                Registration updated=new Registration(urid,nstudentid,ncourseid);
                System.out.println(service.updateRegistration(updated)? "Updated": "Failed");
                break;
            case 5:
                System.out.print("Reg ID to delete: ");
                System.out.println(service.deleteRegistration(sc.nextInt()) ? "Deleted":"Failed");
                sc.nextLine();
                break;
            case 6:
                System.out.print("Enter Student ID: ");
                service.getRegistrationsByStudent(sc.nextLine())
                         .forEach(x->System.out.println(x.getRegId()+"|"+x.getCourseId()));
                break;
            case 7:
                System.out.print("Enter Course ID: ");
                service.getRegistrationsByCourse(sc.nextLine())
                         .forEach(x->System.out.println(x.getRegId()+"|"+x.getStudentId()));
                break;
            default:
                System.out.println("Invalid Option!");
        }}

    }



       }
    

