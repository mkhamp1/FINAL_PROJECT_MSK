/**
 * The abstract Item class represents a general media item in the library's
 * catalog. It stores common properties such as title, loan duration, daily
 * late fee rate, and current checkout status.
 *
 * @author Myra Khampadith
 * @version 1.1
 */
public abstract class Item {
	private String title;
	private int loanDays;
	private double lateRate;
	private boolean checkedOut;
	private Patron checkedOutBy;

	protected Item() {
		title = "";
		loanDays = 0;
		lateRate = 0.0;
		checkedOut = false;
		checkedOutBy = null;
	}

	protected Item(String title, int loanDays, double lateRate) {
		this.title = title;
		this.loanDays = loanDays;
		this.lateRate = lateRate;
		this.checkedOut = false;
		this.checkedOutBy = null;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getLoanDays() {
		return loanDays;
	}

	public void setLoanDays(int loanDays) {
		this.loanDays = loanDays;
	}

	public double getLateRate() {
		return this.lateRate;
	}

	/**
	 * Calculates the total late fee based on the number of days overdue.
	 */
	public double calculateLateFee(int daysLate) {
		if (daysLate <= 0) {
			return 0.0;
		}
		return daysLate * lateRate;
	}

	public boolean isCheckedOut() {
		return checkedOut;
	}

	public void setCheckedOut(boolean checkedOut) {
		this.checkedOut = checkedOut;
	}

	public Patron getCheckedOutBy() {
		return checkedOutBy;
	}

	public void setCheckedOutBy(Patron checkedOutBy) {
		this.checkedOutBy = checkedOutBy;
	}

	@Override
	public String toString() {
	String status;

	if (checkedOut && checkedOutBy != null) {
		status = "Checked out by " + checkedOutBy.getName();
	} else {
		status = "Available";
	}

	String itemType = getClass().getSimpleName();

	return "[" + itemType + "] " + title + " (Loan: " + loanDays + " days) - " + status;
}
}
