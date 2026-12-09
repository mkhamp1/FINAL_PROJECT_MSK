/**
 * The Book class represents a book in the library's catalog.
 * It extends Item and applies a book-specific daily late fee rate.
 *
 * @author Myra Khampadith
 * @version 1.0
 */
public class Book extends Item {
	private static final double BOOK_LATE_RATE = 0.25;

	public Book() {
		super();
	}

	public Book(String title, int loanDays) {
		super(title, loanDays, BOOK_LATE_RATE);
	}
}
