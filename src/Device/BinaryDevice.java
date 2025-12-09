package Device;

public abstract class BinaryDevice implements Device {
	boolean on = false;
	
	@Override
	public boolean getState() {
		return on;
	}

	@Override
	public void turnOn() {
		on = true;
	}

	@Override
	public void turnOff() {
		on = false;
	}

	@Override
	public String toString() {
		return "Device " + this.getClass().getSimpleName() + "'s switch is set to " + on;
	}
}
