
package com.example.studentmanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins="http://localhost:3000")
public class StudentController {

@Autowired
StudentService service;

@PostMapping
public ResponseEntity<Student> addStudent(@RequestBody Student s){
return ResponseEntity.ok(service.saveStudent(s));
}

@GetMapping
public ResponseEntity<List<Student>> getStudents(){
return ResponseEntity.ok(service.getAllStudents());
}

@PutMapping("/{id}")
public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student s){
return ResponseEntity.ok(service.updateStudent(id,s));
}

@DeleteMapping("/{id}")
public ResponseEntity<String> deleteStudent(@PathVariable Long id){
service.deleteStudent(id);
return ResponseEntity.ok("Student Deleted");
}

}
