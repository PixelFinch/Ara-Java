package sokoban;

import java.util.Arrays;

public class Level extends Game {
	public Integer targetCount;
	public String levelName;
	public int levelHeight;
	public int levelWidth;
	public String levelString;
	
	public Placeable[] [] allPlaceables;
	public int moveCount;
	public Integer completed;

	public Level(String newLevelName, int newLevelHeight, int newLevelWidth, String newLevelString) {
		this.levelName = newLevelName;
		this.levelHeight = newLevelHeight;
		this.levelWidth = newLevelWidth;
		this.levelString = newLevelString;
		
		this.completed = 0;
		this.moveCount = 0;
		this.targetCount = 0;
		
		this.allPlaceables = new Placeable[this.levelHeight][this.levelWidth];
		
		int k = 0;
		for (int i = 0; i < levelHeight; i++) {
			for (int j = 0; j < levelWidth; j ++) {
				char character = levelString.charAt(k);
				Placeable newObject = null; 
				switch (character) {
					case 'x': newObject = new Crate(i, j);
						break;
					case '.': newObject = new Empty(i, j);
						break;
					case '+': newObject = new Target(i, j);
						targetCount += 1;
						break;
					case '#': newObject = new Wall(i, j);
						break;
					case 'w': newObject = new Worker(i, j);
				}
				allPlaceables[i] [j] = newObject;
				k += 1;
			}
		}
		//System.out.println("all placables" + Arrays.deepToString(allPlaceables));

	}
	
	public String toString() {	
		String mapToString = "";
		for (Placeable[] aPlacable : allPlaceables) {
			for (Placeable row : aPlacable) {
				mapToString += row;
			}
			mapToString += "\n";
		}
		
		return String.format("%s\n%smove %d\ncompleted %d of %d\n", levelName, 
			mapToString, moveCount, completed, targetCount);
	}

	public Integer getWidth() {
		return this.levelWidth;
	}

	public Integer getHeight() {
		return this.levelHeight;
	}

	public Integer getMoveCount() {
		return this.moveCount;
	}

	public String getName() {
		return this.levelName.toString();
	}

	public Integer getCompletedCount() {
		return this.completed;
	}
	
	
}
