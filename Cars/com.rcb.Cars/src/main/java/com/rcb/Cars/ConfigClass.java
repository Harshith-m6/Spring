package com.rcb.Cars;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Lazy;

@ComponentScan("com.rcb.Cars")
@Configuration
public class ConfigClass {
	
	@DependsOn("petrolEngine")
	@Lazy
	public CNGEngine cngEngine()
	{
		return new CNGEngine();
	}
	
	

}
