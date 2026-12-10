package com.studentmanagement.dao;

import com.studentmanagement.db.DBConnection;
import com.studentmanagement.model.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {


    // Add Student
    public boolean addStudent(Student student) {

        String sql = "INSERT INTO Students(Name, Email) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }


    // Get All Students
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {


            while (rs.next()) {

                Student student = new Student();

                student.setStudentID(rs.getInt("StudentID"));
                student.setName(rs.getString("Name"));
                student.setEmail(rs.getString("Email"));

                students.add(student);
            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        return students;
    }
}