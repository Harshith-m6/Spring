package com.rcb.VehicleSpring;

import org.springframework.stereotype.Component;

@Component
public class Car implements Vehicle {

	@Override
	public void drive() {
		System.out.println("Iam Dirving the Car");
		
	}

}
