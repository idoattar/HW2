package il.ac.tau.cs.software1.inventory;

public interface Collectible {
	@Override 
	public float getWeight(){
		return 1.0f;
	}

	public float getPrice(){
		return 12.0f;
	}
}
