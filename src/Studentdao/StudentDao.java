package Studentdao;

import lombok.SneakyThrows;
import model.Student;
import util.Connectionutil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    // crud

    public void createStudent(Student student) {
        Connection connection = Connectionutil.getconnection();
        String query = "insert into student(name,email,phone) values(?,?,?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setString(3, student.getPhone());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("sql issue " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                System.out.println("issue while closing the connection");
            }
        }
        System.out.println("student recorded inserted");
    }

    public void updateStudent(Student student) {
        Connection connection = Connectionutil.getconnection();
        String query = "update student set name=?, email=? ,phone=?  where id=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setString(3, student.getPhone());
            preparedStatement.setInt(4, student.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("sql issue " + e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                System.out.println("issue while close the connection");
            }
        }
        System.out.println("record updated");
    }

    @SneakyThrows
    public void deleteStudent(int id) {
        Connection connection = Connectionutil.getconnection();
        String query = "delete from student where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        preparedStatement.executeUpdate();
        connection.close();
        System.out.println("student record updated");
    }

    @SneakyThrows
    public Student getStudentById(int id) {
        Connection connection = Connectionutil.getconnection();
        String query = "select * from student where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(query);
        preparedStatement.setInt(1, id);
        ResultSet resultSet = preparedStatement.executeQuery();

        Student student = new Student();

        while (resultSet.next()) {
            student.setId(resultSet.getInt("id"));
            student.setName(resultSet.getString("name"));
            student.setPhone(resultSet.getString("phone"));
            student.setEmail(resultSet.getString("email"));
        }
        connection.close();
        return student;
    }

    @SneakyThrows
    public List<Student> getAllStudent() {
        List<Student> studentList = new ArrayList<>();
        Connection connection = Connectionutil.getconnection();

        String query = "select * from student";
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(query);

        while (resultSet.next()) {
            Student student = new Student();
            student.setId(resultSet.getInt("id"));
            student.setName(resultSet.getString("name"));
            student.setPhone(resultSet.getString("phone"));
            student.setEmail(resultSet.getString("email"));

            studentList.add(student);
        }


        connection.close();

        return studentList;
    }
}