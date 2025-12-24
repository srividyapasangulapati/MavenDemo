package com.testing.DemoMaven;

public class Audi implements Car {
@Override
public void move() {
	System.out.println("Audi is moving");
}
public static void main(String[] args) {
	Audi car1=new Audi();
	car1.move();
	Car car = () -> {
		System.out.println("car is moving");
    };
    car.move();
}
}
