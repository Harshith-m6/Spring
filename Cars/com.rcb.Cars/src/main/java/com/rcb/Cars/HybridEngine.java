package com.rcb.Cars;

import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Order(1)
@DependsOn("petrolEngine")
public class HybridEngine implements Engine{
	
	
	public HybridEngine()
	{
		System.out.println("Hybrid Car is Ready");
	}
	

	public void drive()
	{
		System.out.println("Driving Hybrid engine uses both petrol and electricity");
	}

}
