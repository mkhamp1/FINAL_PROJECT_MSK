import java.util.Scanner;

/**
 * The Application class is the entry point and text-based user interface
 * for the Library Management System. It allows users to manage patrons, update the
 * media catalog, and process item checkouts and returns.
 *
 * @author Myra Khampadith
 * @version 1.1
 */
public class Application {

	/**
	 * Safely reads an integer from the console without crashing on invalid text input.
	 */
	private static int readInt(Scanner scnr) {
		while (true) {
			String input = scnr.nextLine().trim();
			try {
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Please enter a valid integer:");
			}
		}
	}

	/**
	 * Starts interactive console menu loop for managing the library.
	 */
	public static void main(String[] args) {
		Library myLibrary = new Library();
		Scanner scnr = new Scanner(System.in);

		while (true) {
			System.out.println("\nWelcome to the Library.");
			System.out.println("What would you like to do?");
			System.out.println("------------------------");
			System.out.println("1. View Patrons");
			System.out.println("2. View Catalog");
			System.out.println("3. Check out an item");
			System.out.println("4. Return an item");
			System.out.println("5. Exit");

			int choice = readInt(scnr);

			switch (choice) {
				case 1:
					myLibrary.displayPatrons();
					System.out.println();

					System.out.println("What would you like to do?");
					System.out.println("------------------------");
					System.out.println("1. Add a new patron");
					System.out.println("2. Modify patron name");
					System.out.println("3. Remove a patron");
					System.out.println("4. Exit");

					int patronChoice = readInt(scnr);

					switch (patronChoice) {
						case 1:
							System.out.println("What is the name of the new patron?");
							String patronName = scnr.nextLine().trim();
							if (patronName.isEmpty()) {
								System.out.println("Patron name cannot be empty.");
								break;
							}
							if (myLibrary.findPatron(patronName) != null) {
								System.out.println("A patron with that name already exists.");
								break;
							}
							myLibrary.addPatron(new Patron(patronName));
							System.out.println("Patron added.");
							break;

						case 2:
							System.out.println("What is the name of the patron you would like to change?");
							String oldPatronName = scnr.nextLine().trim();
							Patron patronToModify = myLibrary.findPatron(oldPatronName);

							if (patronToModify == null) {
								System.out.println("Patron not found.");
								break;
							}

							System.out.println("What is the new name for the patron?");
							String newPatronName = scnr.nextLine().trim();
							if (newPatronName.isEmpty()) {
								System.out.println("Patron name cannot be empty.");
								break;
							}
							patronToModify.setName(newPatronName);
							System.out.println("Patron updated.");
							break;

						case 3:
							System.out.println("What is the name of the patron you would like to remove?");
							String patronNameToRemove = scnr.nextLine().trim();
							Patron patronToRemove = myLibrary.findPatron(patronNameToRemove);

							if (patronToRemove == null) {
								System.out.println("Patron not found.");
								break;
							}

							if (!patronToRemove.getMediaTitles().isEmpty()) {
								System.out.println("Cannot remove patron while they still have items checked out.");
								break;
							}

							myLibrary.removePatron(patronToRemove);
							System.out.println("Patron removed.");
							break;

						case 4:
							break;

						default:
							System.out.println("Invalid choice. Please try again.");
					}
					break;

				case 2:
					myLibrary.displayCatalog();
					System.out.println();

					System.out.println("What would you like to do?");
					System.out.println("------------------------");
					System.out.println("1. Add a new item");
					System.out.println("2. Modify item data");
					System.out.println("3. Remove an item");
					System.out.println("4. Exit");

					int itemChoice = readInt(scnr);

					switch (itemChoice) {
						case 1:
							System.out.println("Would you like to add a book, DVD, or magazine?");
							String mediaType = scnr.nextLine().trim();

							if (!mediaType.equalsIgnoreCase("book")
									&& !mediaType.equalsIgnoreCase("dvd")
									&& !mediaType.equalsIgnoreCase("magazine")) {
								System.out.println("Sorry, this library only carries books, DVDs, and magazines. Please try again.");
								break;
							}

							System.out.println("What is the title of the " + mediaType + "?");
							String mediaTitle = scnr.nextLine().trim();
							if (mediaTitle.isEmpty()) {
								System.out.println("Title cannot be empty.");
								break;
							}

							System.out.println("How many days can this " + mediaType + " be checked out for?");
							int mediaLoanDays = readInt(scnr);
							if (mediaLoanDays <= 0) {
								System.out.println("Loan days must be greater than 0.");
								break;
							}

							Item newItem = null;
							switch (mediaType.toLowerCase()) {
								case "book":
									newItem = new Book(mediaTitle, mediaLoanDays);
									break;
								case "dvd":
									newItem = new DVD(mediaTitle, mediaLoanDays);
									break;
								case "magazine":
									newItem = new Magazine(mediaTitle, mediaLoanDays);
									break;
							}

							myLibrary.addMedia(newItem);
							System.out.println("Item added to catalog.");
							break;

						case 2:
							System.out.println("What do you want to modify?");
							System.out.println("------------------------");
							System.out.println("1. Title");
							System.out.println("2. Loan days");
							System.out.println("3. Exit");

							int modifyChoice = readInt(scnr);

							switch (modifyChoice) {
								case 1:
									System.out.println("What is the title of the item you would like to modify?");
									String titleToModify = scnr.nextLine().trim();
									Item itemToModify = myLibrary.findItem(titleToModify);

									if (itemToModify == null) {
										break;
									}

									System.out.println("What would you like to change the title to?");
									String newTitle = scnr.nextLine().trim();
									if (newTitle.isEmpty()) {
										System.out.println("Title cannot be empty.");
										break;
									}

									itemToModify.setTitle(newTitle);
									System.out.println("Title updated.");
									break;

								case 2:
									System.out.println("What is the title of the item you would like to modify?");
									String titleToModifyLoanDays = scnr.nextLine().trim();
									Item itemToModifyLoanDays = myLibrary.findItem(titleToModifyLoanDays);

									if (itemToModifyLoanDays == null) {
										break;
									}

									System.out.println("What would you like to change the duration to?");
									int newLoanDays = readInt(scnr);
									if (newLoanDays <= 0) {
										System.out.println("Loan days must be greater than 0.");
										break;
									}

									itemToModifyLoanDays.setLoanDays(newLoanDays);
									System.out.println("Loan duration updated.");
									break;

								case 3:
									break;

								default:
									System.out.println("Invalid choice. Please try again.");
							}
							break;

						case 3:
							System.out.println("What is the title of the item you would like to remove?");
							String itemTitleToRemove = scnr.nextLine().trim();
							Item itemToRemove = myLibrary.findItem(itemTitleToRemove);

							if (itemToRemove == null) {
								break;
							}

							if (itemToRemove.isCheckedOut()) {
								System.out.println("Cannot remove an item that is currently checked out.");
								break;
							}

							myLibrary.removeItem(itemToRemove);
							System.out.println("Item removed from catalog.");
							break;

						case 4:
							break;

						default:
							System.out.println("Invalid choice. Please try again.");
					}
					break;

				case 3:
					System.out.println("What is the name of the patron checking out the item?");
					String patronNameCheckOut = scnr.nextLine().trim();
					Patron patron = myLibrary.findPatron(patronNameCheckOut);

					if (patron == null) {
						System.out.println("Patron not found.");
						break;
					}

					System.out.println("What is the title of the item being checked out?");
					String itemTitleToCheckOut = scnr.nextLine().trim();
					Item itemToCheckOut = myLibrary.findItem(itemTitleToCheckOut);

					if (itemToCheckOut == null) {
						break;
					}

					myLibrary.checkOutMedia(itemToCheckOut, patron);
					break;

				case 4:
					System.out.println("What is the title of the item you would like to return?");
					String itemTitleToReturn = scnr.nextLine().trim();
					Item itemToReturn = myLibrary.findItem(itemTitleToReturn);

					if (itemToReturn == null) {
						break;
					}

					if (!itemToReturn.isCheckedOut()) {
						System.out.println("This item isn't checked out.");
						break;
					}

					System.out.println("How many days overdue is this item? (Enter 0 if returned on time)");
					int daysLate = readInt(scnr);
					if (daysLate < 0) {
						System.out.println("Days overdue cannot be negative. Defaulting to 0.");
						daysLate = 0;
					}

					double lateFee = myLibrary.returnItem(itemToReturn, daysLate);
					if (lateFee > 0) {
						System.out.printf("Item returned. Late fee owed: $%.2f%n", lateFee);
					} else {
						System.out.println("Item returned on time. No late fee.");
					}
					break;

				case 5:
					System.out.println("Come again.");
					scnr.close();
					return;

				default:
					System.out.println("Invalid choice. Please try again.");
			}
		}
	}
}
