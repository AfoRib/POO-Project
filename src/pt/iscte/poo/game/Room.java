package pt.iscte.poo.game;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import objects.Water;
import objects.BigFish;
import objects.Bomb;
import objects.GameObject;
import objects.HoledWall;
import objects.SmallFish;
import objects.Wall;
import objects.SteelHorizontal;
import objects.Anchor;
import objects.Cup;
import objects.Stone;
import objects.Trap;
import objects.Trunk;
import objects.SteelVertical;
import pt.iscte.poo.utils.Point2D;

public class Room {
	
	private List<GameObject> objects;
	private String roomName;
	private GameEngine engine;
	private int width = 10;
	private int height = 10;
	private Point2D smallFishStartingPosition;
	private Point2D bigFishStartingPosition;
	
	public Room() {
		objects = new ArrayList<GameObject>();
	}

	private void setName(String name) {
		roomName = name;
	}
	
	public String getName() {
		return roomName;
	}
	
	private void setEngine(GameEngine engine) {
		this.engine = engine;
	}

	public void addObject(GameObject obj) {
		objects.add(obj);
		engine.updateGUI();
	}
	
	public void removeObject(GameObject obj) {
		objects.remove(obj);
		engine.updateGUI();
	}
	
	public List<GameObject> getObjects() {
		return objects;
	}

	public void setSmallFishStartingPosition(Point2D heroStartingPosition) {
		this.smallFishStartingPosition = heroStartingPosition;
	}
	
	public Point2D getSmallFishStartingPosition() {
		return smallFishStartingPosition;
	}
	
	public void setBigFishStartingPosition(Point2D heroStartingPosition) {
		this.bigFishStartingPosition = heroStartingPosition;
	}
	
	public Point2D getBigFishStartingPosition() {
		return bigFishStartingPosition;
	}
	
	public static Room readRoom(File f, GameEngine engine) {
		Room r = new Room();
		r.setEngine(engine);
		r.setName(f.getName());
		
		// Read layout from file: each character is a tile
		java.util.List<String> lines = new java.util.ArrayList<>();
		try (java.util.Scanner sc = new java.util.Scanner(f)) {
			while (sc.hasNextLine())
				lines.add(sc.nextLine());
		} catch (java.io.FileNotFoundException e) {
			// fallback: empty 10x10 water
			for (int i = 0; i < 10; i++)
				lines.add("          ");
		}

		int height = lines.size();
		int width = 0;
		for (String line : lines)
			if (line.length() > width)
				width = line.length();
		for (int x = 0; x < width; x++) {
			for (int y = 0; y < height; y++) {
				GameObject water = new Water(r);
				water.setPosition(x, y);
				r.addObject(water);
				}
			}
		
		for (int y = 0; y < height; y++) {
			String line = lines.get(y);
			for (int x = 0; x < width; x++) {
				char c = x < line.length() ? line.charAt(x) : ' ';
				GameObject obj = null;
				switch (c) {
				case 'W':
					obj = new Wall(r);
					break;
				case 'X':
                    obj = new HoledWall(r);
                    break;
				case 'H':
					obj = new SteelHorizontal(r);
					break;
				case 'V':
					// no separate vertical class, reuse horizontal for now
					obj = new SteelHorizontal(r);
					break;
				case 'Y':
					obj = new Bomb(r);
					break;
				case 'A':
					obj = new Anchor(r);
					break;
				case 'C':
					obj = new Cup(r);
					break;
				case 'O':
					obj = new Stone(r);
					break;
				case 'T':
					obj = new Trap(r);
					break;
				case 'Z':
					obj = new Trunk(r);
					break;
				case 'L':
					obj = new SteelVertical(r);
					break;
				case 'B':
					obj = BigFish.getInstance();
					break;
				case 'S':
					obj = SmallFish.getInstance();
					break;
				case ' ': // water
				default:
					obj = new Water(r);
					break;
				}
				if (obj != null) {
					obj.setPosition(x, y);
					r.addObject(obj);
				}
			}
		}
		// store computed dimensions for later queries
		r.width = width;
		r.height = height;

		return r;
		
	}

	public int getWidth() {
		return width;
	}

	public int getHeight() {
		return height;
	}

	public boolean isOutside(Point2D p) {
		if (p == null) return true;
		return p.getX() < 0 || p.getY() < 0 || p.getX() >= width || p.getY() >= height;
	}
	public void removeFish() {
		// Remove fish instances from this room's object list when they are outside
		SmallFish sf = SmallFish.getInstance();
		BigFish bf = BigFish.getInstance();
		if (sf != null && sf.isOutside()) {
			if (objects.contains(sf)) removeObject(sf);
		}
		if (bf != null && bf.isOutside()) {
			if (objects.contains(bf)) removeObject(bf);
		}
	}
}
