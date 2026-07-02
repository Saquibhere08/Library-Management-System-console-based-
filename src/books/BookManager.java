package books;
import purchase.PurchaseBook;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import purchase.PurchaseHistory;


import connection.DBConnection;

public class BookManager {

	public static void userMenu(int userId, String name) {

		Scanner sc = new Scanner(System.in);

		int choice;

		do {

			System.out.println("\n================================");
			System.out.println("WELCOME " + name.toUpperCase());
			System.out.println("================================");

			System.out.println("1. View All Books");
			System.out.println("2. Search Book");
			System.out.println("3. Purchase Book");
			System.out.println("4. Purchase History");
			System.out.println("5. Logout");

			System.out.print("\nEnter Your Choice : ");

			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {

			case 1:

				viewBooks();
				break;

			case 2:

				searchBook();
				break;

			case 3:
			    PurchaseBook.purchaseBook(userId);
			    break;

			case 4:

				PurchaseHistory.viewPurchaseHistory(userId);

				break;

			case 5:

				System.out.println("\nLogged Out Successfully...");
				break;

			default:

				System.out.println("\nInvalid Choice...");

			}

		} while (choice != 5);

	}

	// ---------------- VIEW BOOKS ----------------

	public static void viewBooks() {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = DBConnection.getConnection();

			String query = "SELECT * FROM books";

			ps = con.prepareStatement(query);

			rs = ps.executeQuery();

			System.out.println("\n---------------------------------------------------------------");
			System.out.printf("%-8s %-25s %-20s %-10s%n",
					"ID", "BOOK NAME", "AUTHOR", "PRICE");
			System.out.println("---------------------------------------------------------------");

			while (rs.next()) {

				System.out.printf("%-8d %-25s %-20s %-10.2f%n",

						rs.getInt("book_id"),

						rs.getString("book_name"),

						rs.getString("author"),

						rs.getDouble("price"));

			}

			System.out.println("---------------------------------------------------------------");

		}

		catch (Exception e) {

			e.printStackTrace();

		}

		finally {

			try {

				if (rs != null)
					rs.close();

				if (ps != null)
					ps.close();

				if (con != null)
					con.close();

			}

			catch (Exception e) {

				e.printStackTrace();

			}

		}

	}

	// ---------------- SEARCH BOOK ----------------

	public static void searchBook() {

		Scanner sc = new Scanner(System.in);

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			System.out.print("\nEnter Book Name : ");

			String book = sc.nextLine();

			con = DBConnection.getConnection();

			String query = "SELECT * FROM books WHERE book_name LIKE ?";

			ps = con.prepareStatement(query);

			ps.setString(1, "%" + book + "%");

			rs = ps.executeQuery();

			if (rs.next()) {

				System.out.println("\nBook Found");

				System.out.println("-----------------------------");

				System.out.println("Book ID : " + rs.getInt("book_id"));

				System.out.println("Book Name : " + rs.getString("book_name"));

				System.out.println("Author : " + rs.getString("author"));

				System.out.println("Category : " + rs.getString("category"));

				System.out.println("Price : " + rs.getDouble("price"));

				System.out.println("Quantity : " + rs.getInt("quantity"));

			}

			else {

				System.out.println("\nBook Not Found...");

			}

		}

		catch (Exception e) {

			e.printStackTrace();

		}

	}

}