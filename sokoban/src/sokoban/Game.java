package sokoban;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Game {
	public int levelCount = 0;
	public List<String> allLevelNames;
	public List<Level> allLevelObjects;
	public int currentLevel;
	
	public Game() {
		this.allLevelNames = new ArrayList<String>();
		this.allLevelObjects = new ArrayList<Level>();
	}

	public void addLevel(String newLevelName, int newLevelHeight, int newLevelWidth, String newLevel) {
		Level level = new Level(newLevelName, newLevelHeight, newLevelWidth, newLevel);
		String levelName = level.getName();
		allLevelObjects.add(level);
		allLevelNames.add(levelName);
		currentLevel = (allLevelNames.size() - 1);
		System.out.println("level " + level);
	}
	
	public String toString() {
			if (this.getLevelCount() == 0) {
				return "no levels";
			} else {
				Level level = allLevelObjects.get(currentLevel);	
				String mapToString = "";
				for (Placeable[] aPlacable : level.allPlaceables) {
					for (Placeable row : aPlacable) {
						mapToString += row;
					}
					mapToString += "\n";
				}
				
				return String.format("%s\n%smove %d\ncompleted %d of %d\n", level.levelName, 
					mapToString, level.moveCount, level.completed, level.targetCount);
			}
		}

	public void move (Direction input) {
		Level level = allLevelObjects.get(currentLevel);	
		Point oldPoint = null;
		for (int i = 0; i < level.getHeight(); i++) {
			for (int j = 0; j < level.getWidth(); j ++) {
				if (level.allPlaceables[i][j].toString() == "w" || level.allPlaceables[i][j].toString() == "W") {
					oldPoint = new Point(i, j);
					break;
				}
			}
		}
		Point newPoint = oldPoint.updatePoint(input); //receive new point object
		
		if (level.allPlaceables[newPoint.y][newPoint.x] instanceof Enterable) {
			Worker newWorker = new Worker(newPoint.y, newPoint.x);
			if (level.allPlaceables[newPoint.y][newPoint.x] instanceof Empty) {
				Empty newEmpty = new Empty(newPoint.y, newPoint.x);	
				newEmpty.addWorker(newWorker);
				//update new point
				level.allPlaceables[newPoint.y][newPoint.x] = newEmpty;
			}
			else if (level.allPlaceables[newPoint.y][newPoint.x] instanceof Target) {
				Target newTarget = new Target(newPoint.y, newPoint.x);
				newTarget.addWorker(newWorker);
				//update new point
				level.allPlaceables[newPoint.y][newPoint.x] = newTarget;
			}
			//update old point
			level.allPlaceables[oldPoint.y][oldPoint.x] = new Empty(oldPoint.y, oldPoint.x);
			level.moveCount += 1;
		}	
		
		else if (level.allPlaceables[newPoint.y][newPoint.x] instanceof Immovable) {
			level.moveCount += 1;
		}
		
		else if (level.allPlaceables[newPoint.y][newPoint.x] instanceof Movable) {
			Point newMovablePoint = newPoint.updatePoint(input); //receive new point object
			Worker newWorker = new Worker(newPoint.y, newPoint.x);
			Crate newCrate = new Crate(newMovablePoint.y, newMovablePoint.x);
			if (level.allPlaceables[newMovablePoint.y][newMovablePoint.x] instanceof Empty) {
				//update new point
				Empty newEmpty = new Empty(newMovablePoint.y, newMovablePoint.x);	
				newEmpty.addCrate(newCrate);
				//update new point
				level.allPlaceables[newMovablePoint.y][newMovablePoint.x] = newEmpty;
			}
			else if (level.allPlaceables[newMovablePoint.y][newMovablePoint.x] instanceof Target) {
				//update new point
				Target newTarget = new Target(newMovablePoint.y, newMovablePoint.x);
				newTarget.addCrate(newCrate);
				//update new point
				level.allPlaceables[newMovablePoint.y][newMovablePoint.x] = newTarget;
				level.completed += 1;
			}
			
			Empty newEmpty = new Empty(newPoint.y, newPoint.x);	
			newEmpty.addWorker(newWorker);
			//update new point
			level.allPlaceables[newPoint.y][newPoint.x] = newEmpty;
			//update old point
			level.allPlaceables[oldPoint.y][oldPoint.x] = new Empty(oldPoint.y, oldPoint.x);
			level.moveCount += 1;
		}
	}


	public int getLevelCount() {
		return this.allLevelNames.size();
	}

	public String getCurrentLevelName() {
		if (this.getLevelCount() == 0) {
			return "no levels";
		} else {
			return allLevelNames.get(currentLevel);
		}
	}

	public List<String> getLevelNames() {
		return allLevelNames;
	}

}