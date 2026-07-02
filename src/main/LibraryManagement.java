package main;

import java.util.Scanner;

import guest.GuestUser;
import user.Login;
import user.Register;

public class LibraryManagement {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int choice;

		do {

			System.out.println("\n========================================");
			System.out.println("      LIBRARY MANAGEMENT SYSTEM");
			System.out.println("========================================");

			System.out.println("1. Create Account");
			System.out.println("2. Login");
			System.out.println("3. Continue as Guest");
			System.out.println("4. Exit");

			System.out.print("\nEnter Your Choice : ");

			choice = sc.nextInt();

			switch (choice) {

			case 1:

				Register.registerUser();
				break;

			case 2:

				Login.loginMenu();
				break;

			case 3:

				GuestUser.guestMenu();
				break;

			case 4:

				System.out.println("\nThank You...");
				System.out.println("Visit Again...");
				break;

			default:

				System.out.println("\nInvalid Choice...");
			}

		} while (choice != 4);

		sc.close();
	}

}