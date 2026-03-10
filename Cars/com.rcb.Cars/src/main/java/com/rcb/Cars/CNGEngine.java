package com.rcb.Cars;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(-1)
public class CNGEngine implements Engine{
	
	public CNGEngine()
	{
		System.out.println("CNG is ready");
	}
	
	public void drive()
	{
		System.out.println("Driving CNG car");
	}

}
