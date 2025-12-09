package Device;

public class Fan extends BinaryDevice {
	@Override
	public String toString() {
		return "this is a fan, it's set to " + on;
	}
}