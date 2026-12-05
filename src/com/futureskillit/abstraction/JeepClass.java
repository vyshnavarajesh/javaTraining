package com.futureskillit.abstraction;

public class JeepClass implements VehicleInterface {

	int speed =10;
	
	@Override
	public void speed(int a) {
		speed = speed * a;
	}

	@Override
	public void brake(int a) {
		speed = speed - a;
	}

	@Override
	public void steering(int a) {
		System.out.println("Steer to left");
	}

	//Jeep class method
	public void showSpeed() {
		System.out.println("speed : "+ speed);
	}
}
