import controller.StudentController;
import model.Student;

public class StudentApp {
    public static void main(String[] args) {
        StudentController studentController=new StudentController();
        Student student=new Student();
        student.setId(1);
        student.setName("suraj");
        student.setEmail("suraj2@gmail");
        student.setPhone("98989898");
        //studentController.createStudent(student);
        //studentController.updateStudent(student);
        //studentController.deleteStudent(1);
      // System.out.println(studentController.getStudentById(4));
        studentController.getAllStudent().forEach(System.out::println);



    }
}
