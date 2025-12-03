package objects;

import pt.iscte.poo.game.Room;

public abstract class ThickObjects extends GameObject implements MovableObject {

    public ThickObjects(Room room) {
        super(room);
    }
}
