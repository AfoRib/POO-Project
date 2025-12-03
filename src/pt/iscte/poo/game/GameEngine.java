package pt.iscte.poo.game;

import java.awt.event.KeyEvent;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

import objects.SmallFish;
import objects.BigFish;
import pt.iscte.poo.gui.ImageGUI;
import pt.iscte.poo.observer.Observed;
import pt.iscte.poo.observer.Observer;
import pt.iscte.poo.utils.Direction;
import pt.iscte.poo.utils.Vector2D;
import pt.iscte.poo.utils.Point2D;

public class GameEngine implements Observer {
	
	private Map<String,Room> rooms;
	private Room currentRoom;
	private int lastTickProcessed = 0;
	private boolean bigFishActive = true;
	private boolean level2Loaded = false;
	private int currentLevel = 0;
	
	public GameEngine() {
		rooms = new HashMap<String,Room>();
		loadGame();
		currentRoom = rooms.get("room0.txt");
		updateGUI();		
		SmallFish.getInstance().setRoom(currentRoom);
		BigFish.getInstance().setRoom(currentRoom);
	}

	private void loadGame() {
		File[] files = new File("./rooms").listFiles();
		for(File f : files) {
			rooms.put(f.getName(),Room.readRoom(f,this));
		}
	}

	@Override
	public void update(Observed source) {

		// if (ImageGUI.getInstance().wasKeyPressed()) {
		// 	int k = ImageGUI.getInstance().keyPressed();
		// 	SmallFish.getInstance().move(Direction.directionFor(k).asVector());
		// 	BigFish.getInstance().move(Direction.directionFor(k).asVector());
		// }
		// int t = ImageGUI.getInstance().getTicks();
		// while (lastTickProcessed < t) {
		// 	processTick();
		// }
		// ImageGUI.getInstance().update();

		if (ImageGUI.getInstance().wasKeyPressed()) {
			int k = ImageGUI.getInstance().keyPressed();
			if (k == KeyEvent.VK_SPACE) {
				bigFishActive = !bigFishActive;
			} else if (Direction.isDirection(k)) {
				Vector2D dir = Direction.directionFor(k).asVector();
				if (bigFishActive) BigFish.getInstance().move(dir);
				else SmallFish.getInstance().move(dir);
				updateGUI();
			}
		}
		int t = ImageGUI.getInstance().getTicks();
		while (lastTickProcessed < t) { 
			processTick();
		}
		ImageGUI.getInstance().update();

		// After each update, check whether both fishes are outside the current room
		checkLevelAdvance();
	}

	private void checkLevelAdvance() {
		if (currentRoom == null) return;
		if (level2Loaded) return;
		Point2D posSmall = SmallFish.getInstance().getPosition();
		Point2D posBig = BigFish.getInstance().getPosition();
		if (posSmall == null || posBig == null) return;
		if (!currentRoom.isOutside(posSmall) || !currentRoom.isOutside(posBig)) return;
		// both fishes are outside
		ImageGUI.getInstance().showMessage("Level up", "You have now passed to level " + (currentLevel + 2));
		// ensure room2.txt exists in map, load if necessary
		String nextRoomName = "room" + (currentLevel + 1) + ".txt";
		Room newRoom = rooms.get(nextRoomName);
		if (newRoom == null) {
			java.io.File f = new java.io.File("./rooms/" + nextRoomName);
			if (f.exists()) {
				newRoom = Room.readRoom(f, this);
				rooms.put(nextRoomName, newRoom);
			} else {
				// try to create a default 10x10 empty room file (all water)
				try {
					try (java.io.PrintWriter pw = new java.io.PrintWriter(f)) {
						for (int i = 0; i < 10; i++) pw.println("          ");
					}
				} catch (java.io.FileNotFoundException e) {
					e.printStackTrace();
				}
				newRoom = Room.readRoom(f, this);
				rooms.put(nextRoomName, newRoom);
			}
		}
		// remove fishes from old room lists if present
		currentRoom.removeObject(BigFish.getInstance());
		currentRoom.removeObject(SmallFish.getInstance());
		// switch
		currentRoom = newRoom;
		SmallFish.getInstance().setRoom(currentRoom);
		BigFish.getInstance().setRoom(currentRoom);
		
		SmallFish.getInstance().setPosition(new Point2D(1, 1));
	    BigFish.getInstance().setPosition(new Point2D(2, 1));
		currentLevel++;
	    
	    level2Loaded = true;   // marcar que já mudaste de nível
	    
		updateGUI();
	}

	private void processTick() {		
		lastTickProcessed++;
	}

	public void updateGUI() {
		if(currentRoom!=null) {
			ImageGUI.getInstance().clearImages();
			ImageGUI.getInstance().addImages(currentRoom.getObjects());
		}
	}
	
}
