package com.example.unit_testing.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class HelloControllerTest {

	@Test
	@DisplayName("test say hello method.....")
	void testSayHello() {
		HelloController controller = new HelloController();
		String response = controller.sayHello();
		assertEquals("Hello, Spring Boot!", response);
		
	}
}
