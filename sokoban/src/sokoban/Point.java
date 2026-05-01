package sokoban;

public class Point {
	int y;
	int x;
	
	public Point (int y, int x) {
		this.y = y;
		this.x = x;
	}
	
	public Point() {
		
	}

	public int getX() {
		return this.x;
	}
	
	public int getY() {
		return this.y;
	}
	
	public Point updatePoint (Direction d) {
		Point newObject = null; 
		switch(d) {
			case UP: newObject = new Point(this.y - 1, this.x);
				break;
			case DOWN: newObject = new Point(this.y + 1, this.x);
				break;
			case LEFT: newObject = new Point(this.y, this.x - 1);
				break;
			case RIGHT: newObject = new Point(this.y, this.x + 1);
				break;
		}
		return newObject;
	}

	@Override
	public String toString() {
		return y + "," + x;
	}
	
	
}
