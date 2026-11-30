package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collected;
	private int totallyStored;

	public NaiveInventory() {
		this.collected = new Collectible[INITIAL_CAPACITY];
		this.totallyStored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (totallyStored == collected.length){
			Collectible [] doubledArr = new Collectible[collected.length *2];
			for (int i = 0; i < totallyStored; i++){
				doubledArr[i] = collected[i];
			}
			collected = doubledArr;
		}
		collected[totallyStored] = collectible;
		totallyStored++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for (int i = 0; i < totallyStored ; i++){
			totalWeight += collected[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return totallyStored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collected;
	}
}
