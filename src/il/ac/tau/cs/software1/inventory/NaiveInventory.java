package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] collectibles = new Collectible[INITIAL_CAPACITY];
	private int count = 0;


	public NaiveInventory() {
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collectibles.length) {
			Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
			System.arraycopy(collectibles, 0, newCollectibles, 0, collectibles.length);
			collectibles = newCollectibles;
		}
		collectibles[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.f;
		for (int i = 0; i < count; i++) {
			totalWeight += collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	public Collectible[] getCollArr() {
		return collectibles;
	}
}
