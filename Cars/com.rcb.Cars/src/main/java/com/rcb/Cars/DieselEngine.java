package com.rcb.Cars;

import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Order(4)
public class DieselEngine implements Engine{
	
	public DieselEngine()
	{
		System.out.println("Diesel Car is Ready");
	}
	
	public void drive()
	{
		System.out.println("Driving Diesel car");
	}
}
