package objects;

import pt.iscte.poo.game.Room;

public class Buoy extends GameObject implements MovableObject {

	public Buoy(Room room) {
		super(room);
	}

	@Override
	public String getName() {
		return null;
	}

	@Override
	public int getLayer() {
		return 2;
	}

	@Override
	public boolean isMovable(Object obj) {
		return false;
	}

}
