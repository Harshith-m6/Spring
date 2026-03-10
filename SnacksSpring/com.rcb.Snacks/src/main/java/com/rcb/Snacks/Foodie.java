package com.rcb.Snacks;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Foodie {

	public static void main(String[] args) {
		System.out.println("I want to eat Snacks");
		ApplicationContext context = new AnnotationConfigApplicationContext(CommonClass.class);
		Eat eat = context.getBean(Eat.class);
		eat.snakcs.eat();
	}

}
