package com.rcb.Cars;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Order(4)
public class ElectricEngine implements Engine {
	
	public ElectricEngine()
	{
		System.out.println("Electric Car is ready");
	}
	
	public void drive() {
		System.out.println("Driving Electric Car");
	}
}
