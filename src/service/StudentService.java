package service;

import Studentdao.StudentDao;
import model.Student;

import java.util.List;

public class StudentService {

    StudentDao studentDao=new StudentDao();

    public void createStudent(Student student){
        studentDao.createStudent(student);

    }
    public void updateStudent(Student student){
        studentDao.updateStudent(student);

    }

    public void deleteStudent(int id) {
        studentDao.deleteStudent(id );
    }

    public  Student getStudentById(int id ){
        return studentDao.getStudentById(id);

    }

    public List<Student> getAllStudent(){
        return studentDao.getAllStudent();
    }
}
