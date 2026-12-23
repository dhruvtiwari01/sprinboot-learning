package com.example.demo.controller;

import com.example.demo.repo.Studentrepo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.StudentService;
import com.example.demo.entity.Student;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final Studentrepo studentrepo;
    private StudentService studentservice;
    public StudentController(StudentService studentService, Studentrepo studentrepo){
        this.studentservice = studentService;
        this.studentrepo = studentrepo;
    }
    @PostMapping("/create")
    public Student Createstudent(@RequestBody Student student){
       
        Student createdStudent = studentservice.createstudent(student);
        return createdStudent;

    }
    @GetMapping("/get/{id}")
    public ResponseEntity getMethodName(@PathVariable Long id ) {
        Student studentrep = studentservice.getstudent(id);
        if(studentrep==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentrep);}

        @PutMapping("/update/{id}")
    public ResponseEntity<Student> updatestudent(@PathVariable Long id,@RequestBody Student studentreq) {
        Student studentrep = studentservice.updateStudent(id,studentreq);

        if(studentrep==null){
            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(studentrep);
    
}
@DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
       Boolean isDeleted = studentservice.deleteStudent(id);
    
     if(!isDeleted){
        return ResponseEntity.notFound().build();

     }
     return ResponseEntity.ok("Record Not Found");

}
    }
