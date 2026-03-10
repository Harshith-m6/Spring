package com.rcb.VehicleSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Rider {
	
	public static void main(String[] args) {
		System.out.println("Iam want to go on a Drive");
		ApplicationContext context = new  AnnotationConfigApplicationContext(CommonClass.class);
		Drive drive = context.getBean(Drive.class);
		drive.setVehicle(context.getBean(Car.class));
		drive.getVehicle().drive();
		
	}

}
