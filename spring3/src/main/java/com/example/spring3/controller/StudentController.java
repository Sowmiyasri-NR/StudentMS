//package com.example.spring3.controller;
//
//import org.springframework.web.bind.annotation.*;
//import com.example.spring3.model.Student;
//import com.example.spring3.service.StudentService;
//
//@RestController
//@RequestMapping("/student")
//public class StudentController {
//
//    private final StudentService studentService;
//
//    public StudentController(StudentService studentService){
//        this.studentService = studentService;
//    }
//    @PostMapping
//    public String createStudent(@RequestBody Student student){
//        return studentService.addStudent(student);
//    }
//    @GetMapping()
//    public String testStudent() {
//        return "Student endpoint is alive 🔥";
//    }
//    }

//*****************************************************
//CRUD OPERATION
//*****************************************************

//package com.example.spring3.controller;
//
//import com.example.spring3.model.Student;
//import com.example.spring3.service.StudentService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@CrossOrigin(origins = "http://localhost:5173")
//@RestController
//@RequestMapping("/student")
//public class StudentController {
//
//    private final StudentService studentService;
//
//    public StudentController(StudentService studentService) {
//        this.studentService = studentService;
//    }
//
//    @PostMapping
//    public String createStudent(@RequestBody Student student) {
//        return studentService.addStudent(student);
//    }
//
////    @GetMapping
////    public String testStudent() {
////        return "Student endpoint is alive 🔥";
////    }
//
//    @GetMapping("/all")
//    public List<Student> getAllStudents() {
//        return studentService.getAllStudents();
//    }
//
//    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable Long id) {
//        return studentService.getStudentById(id);
//    }
//
//    @PutMapping("/{id}")
//    public String updateStudent(@PathVariable Long id, @RequestBody Student student) {
//        return studentService.updateStudent(id, student);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteStudent(@PathVariable Long id) {
//        return studentService.deleteStudent(id);
//    }
//}

//*******************************
//Using @Data
//**********************************
package com.example.spring3.controller;

import com.example.spring3.model.Student;
import com.example.spring3.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public String createStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public String updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }
}