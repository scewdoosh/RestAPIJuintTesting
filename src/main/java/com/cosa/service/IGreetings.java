package com.cosa.service;

import com.cosa.model.Student;


public interface IGreetings {
	String generateWish(String name);
	Boolean addStudent(Student st);
}
