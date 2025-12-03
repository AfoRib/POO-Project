package objects;

import pt.iscte.poo.game.Room;
import pt.iscte.poo.utils.Point2D;
import pt.iscte.poo.utils.Vector2D;

public abstract class GameCharacter extends GameObject implements MovableObject {

    public GameCharacter(Room room) {
        super(room);
    }
    public void move(Vector2D dir) {
        // Random rand = new Random();
        // Point2D destination = new Point2D(rand.nextInt(10), rand.nextInt(10)); 
        // setPosition(destination);

        if (dir == null) return;
        Point2D next = getPosition().plus(dir);
        if (isBlocked(next)) return; // Check if the next position is blocked
        setPosition(next);
    }

    private boolean isBlocked(Point2D pos) {
//        for (GameObject obj : getRoom().getObjects()) {
//            if (obj.getPosition() == null) continue;
//            if (!obj.getPosition().equals(pos)) continue;
//            if(obj == this) continue; // dont colide with yourself
//            // Only consider objects that are actually at the target position
//            if (obj.isBlocking()) return true; // blocked by an immovable/blocking object
//            // do not block on unrelated objects elsewhere in the room
//            if (obj.isCharacter()) return true;
//        }
//        return false;
    	if (getRoom() == null) 
    		return false; // segurança

        for (GameObject obj : getRoom().getObjects()) {
            if (obj.getPosition() == null) 
            	continue;
            if (!obj.getPosition().equals(pos))
            	continue;
            if (obj == this)
            	continue;

            // Caso especial: SteelHorizontal e HoledWall
            if (obj instanceof HoledWall) {
                // Se ESTE personagem não puder passar, bloqueia
                if (!canPassHoledWall()) {
                    return true;
                } else {
                    // Pode passar → ignora estes objetos
                    continue;
                }
            }

            // Resto da lógica normal de colisão
            if (obj.isBlocking())
            	return true;
            if (obj.isCharacter())
            	return true;
        }
        return false;
    }
    
    /**
     * Por defeito, nenhum GameCharacter passa SteelHorizontal / HoledWall.
     * O SmallFish vai sobrescrever isto para devolver true.
     */
    protected boolean canPassHoledWall() {
        return false;
    }
    
    
    @Override
    public boolean isCharacter() {
    	return true;
    }
    

    @Override
    public int getLayer() {
        return 2;
    }

    /**
     * Returns true when this character is outside its current room
     * (no position or position outside room bounds).
     */
    public boolean isOutside() {
        if (getPosition() == null) return true;
        if (getRoom() == null) return true;
        return getRoom().isOutside(getPosition());
    }
}