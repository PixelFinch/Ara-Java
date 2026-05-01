package sokoban;

public class Worker extends Movable {
	private char workerSymbol;

	public Worker(int y, int x) {
		super(y, x);
		this.setWorkerSymbol('w');
	}

	public char getWorkerSymbol() {
		return workerSymbol;
	}

	public void setWorkerSymbol(char workerSymbol) {
		this.workerSymbol = workerSymbol;
	}

	@Override
	public String toString() {
		return "w";
	}
	
}
