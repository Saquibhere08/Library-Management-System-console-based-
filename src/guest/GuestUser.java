package guest;

import java.util.Scanner;

import books.BookManager;

public class GuestUser {

	public static void guestMenu() {

		Scanner sc = new Scanner(System.in);

		int choice;

		do {

			System.out.println("\n==================================");
			System.out.println("        GUEST USER MENU");
			System.out.println("==================================");

			System.out.println("1. View All Books");
			System.out.println("2. Search Book");
			System.out.println("3. Purchase Book");
			System.out.println("4. Back");

			System.out.print("\nEnter Your Choice : ");

			choice = sc.nextInt();
			sc.nextLine();

			switch(choice) {

			case 1:

				BookManager.viewBooks();
				break;

			case 2:

				BookManager.searchBook();
				break;

			case 3:

				System.out.println("\n==================================");
				System.out.println("Guest Users Cannot Purchase Books.");
				System.out.println("Please Login or Register First.");
				System.out.println("==================================");
				break;

			case 4:

				System.out.println("\nReturning To Main Menu...");
				break;

			default:

				System.out.println("\nInvalid Choice...");

			}

		} while(choice != 4);

	}

}