//package com.example.spring3.service;
//
//import org.springframework.stereotype.Service;
//import com.example.spring3.model.Student;
//import com.example.spring3.repository.StudentRepository;
//
//@Service
//public class StudentService {
//
//    private final StudentRepository studentRepository;
//
//    // Constructor injection
//    public StudentService(StudentRepository studentRepository){
//        this.studentRepository = studentRepository;
//    }
//
//    public String addStudent(Student student){
//        studentRepository.save(student); // ✅ This saves to DB
//        return "Student " + student.getName() + " added successfully";
//    }
//}

//**************************************************************************
//CRUD OPERATION
//******************************************************************************

//package com.example.spring3.service;
//
//import com.example.spring3.model.Student;
//import com.example.spring3.repository.StudentRepository;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class StudentService {
//
//    private final StudentRepository studentRepository;
//
//    public StudentService(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }
//
//    public String addStudent(Student student) {
//        studentRepository.save(student);
//        return "Student " + student.getName() + " added successfully";
//    }
//
//    public List<Student> getAllStudents() {
//        return studentRepository.findAll();
//    }
//
//    public Student getStudentById(Long id) {
//        return studentRepository.findById(id).orElse(null);
//    }
//
//    public String updateStudent(Long id, Student updatedStudent) {
//        Student existingStudent = studentRepository.findById(id).orElse(null);
//
//        if (existingStudent == null) {
//            return "Student not found";
//        }
//
//        existingStudent.setName(updatedStudent.getName());
//        existingStudent.setAge(updatedStudent.getAge());
//        studentRepository.save(existingStudent);
//
//        return "Student updated successfully";
//    }
//
//    public String deleteStudent(Long id) {
//        Student existingStudent = studentRepository.findById(id).orElse(null);
//
//        if (existingStudent == null) {
//            return "Student not found";
//        }
//
//        studentRepository.deleteById(id);
//        return "Student deleted successfully";
//    }
//} 

//***************************************
//Using @Data
//***************************************
package com.example.spring3.service;

import com.example.spring3.model.Student;
import com.example.spring3.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public String addStudent(Student student) {
        studentRepository.save(student);
        return "Student " + student.getName() + " added successfully";
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public String updateStudent(Long id, Student updatedStudent) {
        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent == null) {
            return "Student not found";
        }

        existingStudent.setName(updatedStudent.getName());
        existingStudent.setAge(updatedStudent.getAge());

        studentRepository.save(existingStudent);
        return "Student updated successfully";
    }

    public String deleteStudent(Long id) {
        Student existingStudent = studentRepository.findById(id).orElse(null);

        if (existingStudent == null) {
            return "Student not found";
        }

        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }
}