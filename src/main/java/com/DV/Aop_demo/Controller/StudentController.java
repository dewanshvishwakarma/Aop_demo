package com.DV.Aop_demo.Controller;


import com.DV.Aop_demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/student")
public class StudentController {

    @Autowired
    StudentService studentService;


    @PostMapping
    public ResponseEntity<String> createStudent(){
        return ResponseEntity.ok(studentService.create());
    }
}
