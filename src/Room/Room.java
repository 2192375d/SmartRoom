package Room;
import java.util.ArrayList;

import Device.Device;
import Sensor.Sensor;

public class Room {
	private String name;
	private ArrayList<Sensor> sensors;
	private ArrayList<Device> devices;
	
	public Room(String name) {
	    this.name = name;
	    this.sensors = new ArrayList<>();
	    this.devices = new ArrayList<>();
	}
	
	public void addDevice(Device d) { 
		devices.add(d); 
	}
	public void addSensor(Sensor s) { 
		sensors.add(s); 
	}
	
	public ArrayList<Device> getDevices() {
		return devices;
	}
	
	public ArrayList<Device> getDevice(Class<? extends Device> type) {
		ArrayList <Device> result = new ArrayList<Device>();
		for (Device device: devices) {
			if (type.isInstance(device)) {
				result.add(device);
			}
		}
		return result;
	}
	
	public ArrayList<Sensor> getSensors() {
		return sensors;
	}
	
	public ArrayList<Sensor> getSensor(Class<? extends Sensor> type) {
		ArrayList <Sensor> result = new ArrayList<Sensor>();
		for (Sensor sensor: sensors) {
			if (type.isInstance(sensor)) {
				result.add(sensor);
			}
		}
		return result;
	}
	
	public String toString() {
		String result = 
				"____Room " + name + "____\n" + 
				"devices:\n";
		
		for (Device device: devices) {
			result += device.toString() + "\n";
		}
		
		result += "sensors: \n";
		for (Sensor sensor: sensors) {
			result += sensor.toString() + "\n";
		}
		
		return result;
	}
}
