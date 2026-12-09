import java.util.ArrayList;

/**
 * The Patron class represents a library member who can
 * borrow and return media items. Each patron maintains a personal list of
 * currently checked-out items.
 *
 * @author Myra Khampadith
 * @version 1.1
 */
public class Patron {
	private String name;
	private ArrayList<Item> mediaTitles;

	public Patron(String name) {
		this.name = name;
		this.mediaTitles = new ArrayList<Item>();
	}

	public Patron() {
		this.name = "";
		this.mediaTitles = new ArrayList<Item>();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<Item> getMediaTitles() {
		return mediaTitles;
	}

	@Override
	public String toString() {
		return name + " (Checked out items: " + mediaTitles.size() + ")";
	}
}
