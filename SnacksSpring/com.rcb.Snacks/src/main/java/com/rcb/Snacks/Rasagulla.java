package com.rcb.Snacks;

import org.springframework.stereotype.Component;

@Component
public class Rasagulla implements Snacks {

	@Override
	public void eat() {
		System.out.println("Eating Rasgulla");
	}

}
