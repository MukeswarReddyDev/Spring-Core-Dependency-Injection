package com.tap.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.tap.config.ConfigFile;
import com.tap.pojo.Address;
import com.tap.pojo.Student;

public class Launch {

	public static void main(String[] args) {
		
	AnnotationConfigApplicationContext a	= new AnnotationConfigApplicationContext(ConfigFile.class);
	
	     Student s =(Student) a.getBean("stud");
	     System.out.println(s);
	     
	     Address ad = (Address)a.getBean("addrId1"); 
	     
	     System.out.println(ad);

	}

}
