package com.DV.Aop_demo.Aspect;


import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

     @Before("execution(String com.DV.Aop_demo.Service.StudentService.create())")
     public void loggingService(){
        System.out.println("Student is going to be created");

    }



    @AfterReturning("execution(String com.DV.Aop_demo.Service.StudentService.create())")
    public void loggingAfter(){
        System.out.println("after returning is called");
    }

}
