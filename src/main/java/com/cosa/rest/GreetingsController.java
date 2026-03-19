package com.cosa.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cosa.model.Student;
import com.cosa.service.IGreetings;

@RestController
public class GreetingsController
{

    @Autowired
    private IGreetings greeting;

    @GetMapping("/greet")
    public ResponseEntity<String> getWishes()
    { 
        String res=greeting.generateWish("Vishal");
        return new ResponseEntity<String>(res, HttpStatus.OK);
    }
    
    @PostMapping("/add")
    public ResponseEntity<String> addStudent(@RequestBody Student std) {
    	System.out.println(std);
    	Boolean status = greeting.addStudent(std);
    	String res = "";
    	
    	if(status) {
    		res = "studen data added";
    	}else {
    		res = "student data not added";
    	}
    	return new ResponseEntity<String>(res, HttpStatus.CREATED);
    }
    
}