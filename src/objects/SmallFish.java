package objects;

import pt.iscte.poo.game.Room;

public class SmallFish extends GameCharacter {

	private static SmallFish sf = new SmallFish(null);
	
	private SmallFish(Room room) {
		super(room);
	}

	public static SmallFish getInstance() {
		return sf;
	}
	
	@Override
	public String getName() {
		return "smallFishLeft";
	}

	@Override
	public int getLayer() {
		return 1;
	}
	@Override
    protected boolean canPassHoledWall() {
        return true; // este peixe passa HoledWall
    }
	@Override
	public boolean isMovable(Object obj) {
		if (!(obj instanceof ImmovableObject) && !(obj instanceof GameCharacter) && !(obj instanceof ThickObjects))
			return true;
		return false;
	}

	public boolean isOutside() {
		// TODO Auto-generated method stub
		return false;
	}

}
