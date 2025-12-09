package Room;
import java.util.ArrayList;

import Mode.*;

public class ControlSystem {
	ArrayList<Room> rooms;
	Mode mode;
	
	public ControlSystem() {
		rooms = new ArrayList<Room>();
		mode = new ComfortMode();
	}
	
	public void setMode(Mode mode) {
		this.mode = mode;
	}
	
	public void update() {
		for (Room room: rooms) {
			mode.apply(room);
		}
	}
}
