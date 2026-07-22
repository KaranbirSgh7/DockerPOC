package com.next.studentapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentRepo studentRepo;

    @GetMapping("setStudent/{name}/{age}")
    public Student saveStudent(@PathVariable String name,@PathVariable int age){
        Student student=new Student();
        student.setName(name);
        student.setAge(age);
        return studentRepo.save(student);
    }

    @GetMapping("/getStudents")
    public List<Student> getStudents(){
        return studentRepo.findAll();
    }
}
