package com.rcb.Cars;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Order(3)
public class PetrolEngine implements Engine{
	@Value("1")
	private int litre;
	
	public PetrolEngine()
	{
		System.out.println("Petrol must required before the hybrid or CNG");
	}
	
	public void drive()
	{
		System.out.println("Driving Petrol Car "+litre+" Litre");
	}

}
