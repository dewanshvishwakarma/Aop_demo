package com.DV.Aop_demo.Service;


import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public String create(){
        System.out.println("Student created");

        throw new RuntimeException("exception aa gai");
    //        return "Student created";
    }
}
