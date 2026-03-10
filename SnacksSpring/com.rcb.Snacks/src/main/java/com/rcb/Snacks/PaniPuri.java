package com.rcb.Snacks;

import org.springframework.stereotype.Component;

@Component
public class PaniPuri implements Snacks{

	@Override
	public void eat() {
		System.out.println("Eating PaniPuri");
	}

}
