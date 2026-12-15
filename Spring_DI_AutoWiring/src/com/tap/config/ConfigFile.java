package com.tap.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.tap.pojo.Address;
import com.tap.pojo.Friends;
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
	
	@Bean("addrId2")
	public Address createObject3()
	{
		    Address a = new Address();
		    a.setLaneNum(14);
		    a.setCity("Thupalli");
		    a.setState("Andhara Pradesh");
		    a.setCountry("INDIA");
		    return a;
	}
	
	@Bean("frd")
	public Friends createObject4()
	{
		Friends f = new Friends();
		f.setName1("Hari");
		f.setName2("Balu");
		f.setName3("Charan");
		f.setName4("Pavan");
		return f;
	}
	
	@Bean("stud")
	public Student createObject2()
	{
		Student s = new Student(); // Constructor is used for DI
		s.setId(90);
		s.setName("Mukesh");
		s.setEmail("mukesh@gmail.com");
		s.setMarks(969);                   // setter is used to make DI
		//s.setAddress(createObject1());
		return s;
	}
	


}
