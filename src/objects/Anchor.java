package objects;

import pt.iscte.poo.game.Room;

public class Anchor extends ThickObjects {
	
	public Anchor(Room room) {
		super(room);
	}
	
	@Override
	public String getName() {
		return "anchor";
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
