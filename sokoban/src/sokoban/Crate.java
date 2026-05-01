package sokoban;

public class Crate extends Movable {
	private char crateSymbol;

	public Crate(int y, int x) {
		super(y, x);
		this.setCrateSymbol('x');
	}

	public char getCrateSymbol() {
		return crateSymbol;
	}

	public void setCrateSymbol(char crateSymbol) {
		this.crateSymbol = crateSymbol;
	}

	@Override
	public String toString() {
		return "x";
	}
	
}