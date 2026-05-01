package sokoban;

public class Wall extends Immovable {
	private char wallSymbol;

	public Wall(int y, int x) {
		super(y, x);
		this.setWallSymbol('#');
	}

	public char getWallSymbol() {
		return wallSymbol;
	}

	public void setWallSymbol(char wallSymbol) {
		this.wallSymbol = wallSymbol;
	}

	@Override
	public String toString() {
		return "#";
	}
	
}