package com.rcb.Snacks;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Jalebi implements Snacks{

	@Override
	public void eat() {
		System.out.println("Eating Jalebi");
		
	}

}
