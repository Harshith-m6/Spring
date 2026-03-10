package com.rcb.VehicleSpring;

import org.springframework.stereotype.Component;

@Component
public class Drive {
	
	Vehicle vehicle;

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	
	

}
