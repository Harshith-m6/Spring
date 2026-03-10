package com.rcb.Cars;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	
	public static void main(String[] args) {
		ApplicationContext context =new AnnotationConfigApplicationContext(ConfigClass.class);
		Garage garage = context.getBean(Garage.class);
		garage.drive();
	}

}
