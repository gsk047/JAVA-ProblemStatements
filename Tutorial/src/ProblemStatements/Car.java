package ProblemStatements;

public class Car {

	// Create variables
	String engine;
	String model;
	String color;
	boolean requireTransmissionBoost;
	double tireSize;

	public static void main(String[] args) {
		Car car = new Car();

		// Initialize the variables
		car.engine = "V8";
		car.color = "red";
		car.model = "Mustang";
		car.requireTransmissionBoost = false;
		car.tireSize = 30.1;

		System.out.println("I have " + car.color + " color " + car.model + " car");
		
		car.checkTireSize(car);
		car.checkTireSize(22);
		
		Car newCar = car.createCar();
		
		System.out.println("Color of my new car is " + newCar.color);
	}

	public void checkTireSize(Car carInput) {

		if (carInput.tireSize >= 20) {
			System.out.println("Big Tires");
		} else {
			System.out.println("Standard tires");
		}
	}

	public void checkTireSize(double tireSize) {

		if (tireSize >= 20) {
			System.out.println("Big Tires");
		} else {
			System.out.println("Standard tires");
		}
	}
	
	public Car createCar() {
		Car car = new Car();
		
		car.engine = "V9";
		car.color = "black";
		car.model = "SUV";
		car.requireTransmissionBoost = true;
		car.tireSize = 30.1;
		
		return car;
	}

}
