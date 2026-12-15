package com.tap.Main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tap.pojo.Student;

public class Launch {

	public static void main(String[] args) {
		
		
		String location = "/com/tap/config/applicationContext.xml";
		ApplicationContext a = new ClassPathXmlApplicationContext(location);
		
		 Student s =  (Student) a.getBean(Student.class);
		 Student s1 =  (Student) a.getBean(Student.class);
		 Student s2 =  (Student) a.getBean(Student.class);
		 
		 
		 System.out.println(s);
		 System.out.println(s1);
		 System.out.println(s2);
	}

}

   // this for in autowire = byType if u have two objects and same for autowire = byConstructor also 
 
//<bean class="com.tap.pojo.Address" id="address1" autowire-candidate="false"> 

//<property name="laneNum" value="15"></property>
//<property name="city" value="Thupalli"></property>
//<property name="state" value="Andhra Pradesh"></property>
//<property name="country" value="INDIAN"></property>
//
//</bean>
 