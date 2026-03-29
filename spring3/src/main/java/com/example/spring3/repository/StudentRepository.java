//package com.example.spring3.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//import com.example.spring3.model.Student;
//
//@Repository
//public interface StudentRepository extends JpaRepository<Student, Long> {
//    // save(), findAll(), deleteById() are automatically available
//}

//******************************
//Using @Data
//*******************************
package com.example.spring3.repository;

import com.example.spring3.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}