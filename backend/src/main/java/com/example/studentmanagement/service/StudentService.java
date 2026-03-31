
package com.example.studentmanagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.StudentRepository;

@Service
public class StudentService {

@Autowired
StudentRepository repo;

public Student saveStudent(Student s){
return repo.save(s);
}

public List<Student> getAllStudents(){
return repo.findAll();
}

public Student updateStudent(Long id, Student s){
Student existing=repo.findById(id).get();
existing.setName(s.getName());
existing.setEmail(s.getEmail());
existing.setCourse(s.getCourse());
return repo.save(existing);
}

public void deleteStudent(Long id){
repo.deleteById(id);
}

}
