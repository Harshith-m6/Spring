package com.rcb.Cars;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Garage {
	
	@Autowired
	 List<Engine> engine;
	
	public void drive()
	{
		for(Engine e : engine)
		{
			e.drive();
		}
	}

}
