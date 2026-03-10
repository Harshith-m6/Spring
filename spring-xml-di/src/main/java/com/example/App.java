package com.example;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
public class App {
	public static void main(String[] args) {
		//ApplicationContext is the spring class acts as the central spring container interface
		//--Responsible for creating , configuring and managing beans
		//ClassPathXmlApplicationContext - concrete implementation of ApplicationContext 
		//--it loads spring bean definititions from an XML file located in classpath
		
		ApplicationContext ctx = new ClassPathXmlApplicationContext("spring-config.xml");
		
		Car car = (Car) ctx.getBean("car");
		car.drive();
	}

}
