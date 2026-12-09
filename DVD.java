/**
 * The DVD class represents a DVD in the library's catalog.
 * It extends Item and applies a DVD-specific daily late fee rate.
 *
 * @author Myra Khampadith
 * @version 1.0
 */
public class DVD extends Item {
	private static final double DVD_LATE_RATE = 0.06;

	public DVD() {
		super();
	}

	public DVD(String title, int loanDays) {
		super(title, loanDays, DVD_LATE_RATE);
	}
}
