package com.firstproject.studentmanagementsystem.repository;

import com.firstproject.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long>{

}
