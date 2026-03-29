package com.example.spring3;

import com.example.spring3.model.Student;
import com.example.spring3.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Test
    void testAddStudent() {
    	Student s = new Student(null, "TestUser", 20);
        String result = studentService.addStudent(s);

        assertTrue(result.contains("added"));
    }

    @Test
    void testGetAllStudents() {
        List<Student> list = studentService.getAllStudents();

        assertNotNull(list);
    }
}