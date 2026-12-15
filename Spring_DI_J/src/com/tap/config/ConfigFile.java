package com.tap.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tap.pojo.Address;
import com.tap.pojo.Student;

@Configuration
public class ConfigFile {
	
	@Bean("addrId1")
	public Address createObject1()
	{
		    Address a = new Address();
		    a.setLaneNum(15);
		    a.setCity("Kadiri");
		    a.setState("Andhara Pradesh");
		    a.setCountry("INDIA");
		    return a;
	}
	
	@Bean("stud")
	public Student createObject2()
	{
		Student s = new Student(90,"Mukesh","mukesh@gmail.com",969,createObject1()); // Constructor is used for DI
//		s.setId(403);
//		s.setName("Mukesh");
//		s.setEmail("mukesh@gmail.com");
//		s.setMarks(969);                   // setter is used to make DI
//		s.setAddress(createObject1());
		return s;
	}
	

}
