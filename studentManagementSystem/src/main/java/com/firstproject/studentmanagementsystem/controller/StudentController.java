package com.firstproject.studentmanagementsystem.controller;

import com.firstproject.studentmanagementsystem.entity.Student;
import com.firstproject.studentmanagementsystem.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // Get all students
    @GetMapping
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    //Post new student
    @PostMapping
    public Student creatStudent(@RequestBody @Valid Student student){
        return studentRepository.save(student);
    }

    //update student
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student){
        Student existing = studentRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("student not found"));
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        return studentRepository.save(existing);
    }
    //Delete student
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
        studentRepository.deleteById(id);
    }
}

