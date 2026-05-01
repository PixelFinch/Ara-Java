package sokoban;

public class Empty extends Enterable{
	private char emptySymbol;
	Worker worker;
	Crate crate;

	public Empty(int y, int x) {
		super(y, x);
		this.setEmptySymbol('.');
	}

	public char getEmptySymbol() {
		return emptySymbol;
	}

	public void setEmptySymbol(char emptySymbol) {
		this.emptySymbol = emptySymbol;
	}

	@Override
	public String toString() {
		if (crate != null) {
			return "x";
		}
			
		else if (worker != null) {
			return "w";
		}
		
		else {
			return ".";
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
