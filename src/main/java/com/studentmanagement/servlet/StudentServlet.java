package com.studentmanagement.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private StudentDAO studentDAO;
    private ObjectMapper mapper;


    @Override
    public void init() {
        studentDAO = new StudentDAO();
        mapper = new ObjectMapper();
    }


    // GET ALL STUDENTS
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");

        List<Student> students = studentDAO.getAllStudents();

        response.setContentType("application/json");

        mapper.writeValue(
                response.getWriter(),
                students
        );
    }

    // ADD STUDENT
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");

        Student student = mapper.readValue(
                request.getReader(),
                Student.class
        );


        boolean result = studentDAO.addStudent(student);


        response.setContentType("application/json");


        if(result){
            response.getWriter().write(
                    "{\"message\":\"Student added successfully\"}"
            );
        }
        else{
            response.getWriter().write(
                    "{\"message\":\"Failed to add student\"}"
            );
        }

    }
}