package com.tap.main;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tap.pojo.Employee;

public class Launch {

	public static void main(String[] args) {
		
		
		String location = "/com/tap/config/applicationContext.xml";
		
		ClassPathXmlApplicationContext c = new ClassPathXmlApplicationContext(location);
		
		 Employee e =(Employee) c.getBean("emp1");
		 
		 System.out.println(e);
      

	}

}
