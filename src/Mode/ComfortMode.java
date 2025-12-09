package Mode;

import Room.Room;
import Sensor.*;
import Device.*;
import java.util.ArrayList;

public class ComfortMode implements Mode {
	@Override
	public void apply(Room room) {
		ArrayList<Sensor> sensors = room.getSensors();
		
		for (Sensor sensor: sensors) {
			if (sensor instanceof TemperatureSensor) {
				double temperature = sensor.getReading();
				ArrayList<Device> fans = room.getDevice(Fan.class);
				ArrayList<Device> heaters = room.getDevice(Heater.class);
				
				if (temperature > 26.0) {
					
					for (Device fan: fans) {
						fan.turnOn();
					}
					for (Device heater: heaters) {
						heater.turnOff();
					}
					continue;
				}
				if (temperature < 22.0) {
					for (Device fan: fans) {
						fan.turnOff();
					}
					for (Device heater: heaters) {
						heater.turnOn();
					}
					continue;
				}
				for (Device fan: fans) {
					fan.turnOff();
				}
				for (Device heater: heaters) {
					heater.turnOff();
				}
			}

			if (sensor instanceof LightSensor) {
				double brightness = sensor.getReading();
				ArrayList<Device> blinds = room.getDevice(Blinds.class);
				ArrayList<Device> lamps = room.getDevice(Lamp.class);
				if (brightness < 0.2) {
					for (Device blind: blinds) {
						blind.turnOn();
					}
					for (Device lamp: lamps) {
						lamp.turnOn();
					}
					continue;
				}
				for (Device blind: blinds) {
					blind.turnOff();
				}
				for (Device lamp: lamps) {
					lamp.turnOff();
				}
			}
		}
	}
}
