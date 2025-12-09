package Sensor;

public class LightSensor implements Sensor {
	private double reading = 0.5;

	@Override
	public double getReading() {
		return reading;
	}
	
	@Override
	public String toString() {
		return "LightSensor: current brightness level is " + Double.toString(getReading());
	}
}
