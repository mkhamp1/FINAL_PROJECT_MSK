/**
 * The Magazine class represents a magazine in the library's catalog.
 * It extends Item and applies a magazine-specific daily late fee rate.
 *
 * @author Myra Khampadith
 * @version 1.0
 */
public class Magazine extends Item {
	private static final double MAGAZINE_LATE_RATE = 0.04;

	public Magazine() {
		super();
	}

	public Magazine(String title, int loanDays) {
		super(title, loanDays, MAGAZINE_LATE_RATE);
	}
}
