package objects;

import pt.iscte.poo.game.Room;

public class Cup extends GameObject implements MovableObject {

    public Cup(Room room) {
        super(room);
    }

    @Override
    public String getName() {
        return "cup";
    }

    @Override
    public int getLayer() {
        return 2;
    }

    @Override
    public boolean isMovable(Object obj) {
        if (!(obj instanceof GameCharacter) && !(obj instanceof ImmovableObject))
            return true;
        return false;
    }
}
