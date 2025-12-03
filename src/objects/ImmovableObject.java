package objects;

import pt.iscte.poo.game.Room;

/**
 
Base class for objects that block movement (walls, steel, etc.).*/
public abstract class ImmovableObject extends GameObject {

    public ImmovableObject(Room room) {
        super(room);
    }

    @Override
    public boolean isBlocking() {
        return true;
    }
}