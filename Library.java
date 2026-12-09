import java.util.ArrayList;

/**
 * The Library class manages the library's collection of media items,
 * registered patrons, handling item checkouts, returns, searches, and updates.
 *
 * @author Myra Khampadith
 * @version 1.1
 */
public class Library {
	private ArrayList<Item> catalog = new ArrayList<Item>();
	private ArrayList<Patron> patrons = new ArrayList<Patron>();

	public void addMedia(Item item) {
		catalog.add(item);
	}

	public Item getMedia(int index) {
		return catalog.get(index);
	}

	public void checkOutMedia(Item item, Patron patron) {
		if (!item.isCheckedOut()) {
			item.setCheckedOut(true);
			item.setCheckedOutBy(patron);
			patron.getMediaTitles().add(item);
			System.out.println("\"" + item.getTitle() + "\" checked out to " + patron.getName() + " for " + item.getLoanDays() + " days.");
		} else {
			System.out.println("This item is already checked out.");
		}
	}

	/**
	 * Returns a checked-out media item to the library, updates status,
	 * and returns the calculated late fee.
	 */
	public double returnItem(Item item, int daysLate) {
		if (item.isCheckedOut()) {
			double fee = item.calculateLateFee(daysLate);
			if (item.getCheckedOutBy() != null) {
				item.getCheckedOutBy().getMediaTitles().remove(item);
			}
			item.setCheckedOut(false);
			item.setCheckedOutBy(null);
			return fee;
		} else {
			System.out.println("This item isn't checked out.");
			return 0.0;
		}
	}

	public Item findItem(String title) {
		for (int i = 0; i < catalog.size(); i++) {
			Item item = catalog.get(i);
			if (item.getTitle().equalsIgnoreCase(title)) {
				return item;
			}
		}
		System.out.println("Item not found.");
		return null;
	}

	public void displayCatalog() {
		System.out.println("Current catalog:");
		if (catalog.isEmpty()) {
			System.out.println("  (No items in catalog)");
			return;
		}
		for (Item item : catalog) {
			System.out.println("  - " + item);
		}
	}

	public void removeItem(Item item) {
		catalog.remove(item);
	}

	public Patron findPatron(String name) {
		for (int i = 0; i < patrons.size(); i++) {
			Patron p = patrons.get(i);
			if (p.getName().equalsIgnoreCase(name)) {
				return p;
			}
		}
		return null;
	}

	public void addPatron(Patron patron) {
		patrons.add(patron);
	}

	public Patron getPatron(int index) {
		return patrons.get(index);
	}

	public void displayPatrons() {
		System.out.println("Current patrons:");
		if (patrons.isEmpty()) {
			System.out.println("  (No registered patrons)");
			return;
		}
		for (Patron p : patrons) {
			System.out.println("  - " + p);
		}
	}

	public void removePatron(Patron patron) {
		patrons.remove(patron);
	}
}
