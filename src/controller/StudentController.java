package controller;

import model.Student;
import service.StudentService;

import java.util.List;

public class StudentController {
    StudentService  studentService=new StudentService();

    public void createStudent(Student student){
studentService.createStudent(student);

    }
    public void updateStudent(Student student){
      studentService.updateStudent(student);

    }

    public void deleteStudent(int id) {
        studentService.deleteStudent(id );
    }

    public  Student getStudentById(int id ){
        return studentService.getStudentById(id);

    }

    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }


}
