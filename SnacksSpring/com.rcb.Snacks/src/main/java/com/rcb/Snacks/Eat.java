package com.rcb.Snacks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Eat {
	
	@Autowired
	Snacks snakcs;

}
