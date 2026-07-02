package purchase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import connection.DBConnection;

public class PurchaseBook {

	public static void purchaseBook(int userId) {

		Scanner sc = new Scanner(System.in);

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = DBConnection.getConnection();

			// Disable Auto Commit
			con.setAutoCommit(false);

			System.out.print("\nEnter Book ID : ");
			int bookId = sc.nextInt();

			// ---------------- CHECK BOOK ----------------

			String checkBook = "SELECT * FROM books WHERE book_id=?";

			ps = con.prepareStatement(checkBook);
			ps.setInt(1, bookId);

			rs = ps.executeQuery();

			if (!rs.next()) {

				System.out.println("\nBook Not Found...");
				return;

			}

			String bookName = rs.getString("book_name");
			int quantity = rs.getInt("quantity");

			if (quantity <= 0) {

				System.out.println("\nBook Out Of Stock...");
				return;

			}

			rs.close();
			ps.close();

			// ---------------- UPDATE QUANTITY ----------------

			String updateBook = "UPDATE books SET quantity = quantity - 1 WHERE book_id=?";

			ps = con.prepareStatement(updateBook);
			ps.setInt(1, bookId);

			int update = ps.executeUpdate();

			if (update == 0) {

				throw new Exception("Unable To Update Quantity");

			}

			ps.close();

			// ---------------- INSERT PURCHASE HISTORY ----------------

			String history = "INSERT INTO purchase_history(user_id,book_id) VALUES(?,?)";

			ps = con.prepareStatement(history);

			ps.setInt(1, userId);
			ps.setInt(2, bookId);

			int insert = ps.executeUpdate();

			if (insert == 0) {

				throw new Exception("Purchase History Failed");

			}

			// ---------------- COMMIT ----------------
			System.out.println("\nTransaction Started...");
			System.out.println("Committing Transaction...");
			con.commit();
			

			System.out.println("\n===================================");
			System.out.println("Book Purchased Successfully...");
			System.out.println("Book Name : " + bookName);
			System.out.println("===================================");

		}

		catch (Exception e) {

			try {

				if (con != null) {
					System.out.println("Rolling Back Transaction...");
					con.rollback();

					System.out.println("\n===================================");
					System.out.println("Transaction Failed...");
					System.out.println("Rollback Successful...");
					System.out.println("===================================");

				}

			}

			catch (Exception ex) {

				ex.printStackTrace();

			}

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

}