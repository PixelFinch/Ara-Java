package sokoban;

public abstract class Enterable extends Placeable {
	public boolean crateTrue = false;
	public boolean workerTrue = false;
	
	public Enterable(int y, int x) {
		super(y, x);
	}
	
	public void addWorker(Enterable enterable) {
		enterable.workerTrue = true;
	}

	public void addCrate(Enterable enterable) {
		enterable.crateTrue = true;
	}
	
	public void removeWorker(Enterable enterable) {
		workerTrue = false;
	}

	public void removeCrate(Enterable enterable) {
		crateTrue = false;
	}
}
