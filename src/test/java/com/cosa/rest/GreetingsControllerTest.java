package com.cosa.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.cosa.model.Student;
import com.cosa.service.IGreetings;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(GreetingsController.class)
public class GreetingsControllerTest {
	
	@MockitoBean
	private IGreetings service;
	
	@Autowired
	private MockMvc mockmvc;
	
	@Test
	@Disabled
	void testGetWishes() throws Exception {
		//mocking
		Mockito.when(service.generateWish("Max")).thenReturn("Guten Morgen");
		
		//request object
		MockHttpServletRequestBuilder reqBuilder = MockMvcRequestBuilders.get("/greet");
		ResultActions mvcres = mockmvc.perform(reqBuilder);
		
		MvcResult returnRes = mvcres.andReturn();
		MockHttpServletResponse response = returnRes.getResponse();
		int status = response.getStatus();
		
		//assertion
		assertEquals(200, status);
	}
	
	@Test
	void testAddStudent() throws Exception {
		
		//mocking
		Mockito.when(service.addStudent(ArgumentMatchers.any())).thenReturn(true);
		Student student = new Student(1, "Max", "NYC");
		ObjectMapper obj = new ObjectMapper();
		String json = obj.writeValueAsString(student);
		
		//requestBuilding
		MockHttpServletRequestBuilder rqBuilder = MockMvcRequestBuilders.post("/add").contentType(MediaType.APPLICATION_JSON).content(json);
		ResultActions mvcresult = mockmvc.perform(rqBuilder);
		MvcResult result = mvcresult.andReturn();
		MockHttpServletResponse response = result.getResponse();
		int status = response.getStatus();
		
		//testing
		assertEquals(201, status);
	}
	
}
