package Sensor;

public class TemperatureSensor implements Sensor {
	private double reading = 23.7;
	
	@Override
	public double getReading() {
		return reading;
	}
	
	@Override
	public String toString() {
		return "TemperatureSensor: current temperature is " + Double.toString(getReading());
	}
}
