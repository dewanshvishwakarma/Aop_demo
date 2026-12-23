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



    @AfterReturning(
            value="execution(String com.DV.Aop_demo.Service.StudentService.create())",
             returning="result")
    public void loggingAfter(String result){
        System.out.println("after returning is called and the result is" + result);
    }

    // return collect the target result

}
