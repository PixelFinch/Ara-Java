package sokoban;

public class Target extends Enterable {
	private char targetSymbol;
	Worker worker;
	Crate crate;

	public Target(int y, int x) {
		super(y, x);
		this.setTargetSymbol('x');
	}

	public char getTargetSymbol() {
		return targetSymbol;
	}

	public void setTargetSymbol(char targetSymbol) {
		this.targetSymbol = targetSymbol;
	}

	@Override
	public String toString() {
		if (crate != null) {
			return "X";
		}
			
		else if (worker != null) {
			return "W";
		}
		
		else {
			return "+";
		}
			
	}

	public void addWorker(Worker newWorker) {
		this.worker = newWorker;
	}

	public void addCrate(Crate newCrate) {
		this.crate = newCrate;
	}
	
	public void removeWorker(Enterable enterable) {
		crate = null;
	}

	public void removeCrate(Enterable enterable) {
		worker = null;
	}

}
