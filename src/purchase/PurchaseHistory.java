package purchase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import connection.DBConnection;

public class PurchaseHistory {

	public static void viewPurchaseHistory(int userId) {

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			con = DBConnection.getConnection();

			String query = "SELECT ph.purchase_id, b.book_name, b.author, b.price, ph.purchase_date "
					+ "FROM purchase_history ph "
					+ "JOIN books b ON ph.book_id = b.book_id "
					+ "WHERE ph.user_id=?";

			ps = con.prepareStatement(query);

			ps.setInt(1, userId);

			rs = ps.executeQuery();

			System.out.println("\n==============================================");
			System.out.println("            PURCHASE HISTORY");
			System.out.println("==============================================");

			boolean found = false;

			while (rs.next()) {

				found = true;

				System.out.println("Purchase ID   : " + rs.getInt("purchase_id"));
				System.out.println("Book Name     : " + rs.getString("book_name"));
				System.out.println("Author        : " + rs.getString("author"));
				System.out.println("Price         : " + rs.getDouble("price"));
				System.out.println("Purchase Date : " + rs.getTimestamp("purchase_date"));

				System.out.println("----------------------------------------------");

			}

			if (!found) {

				System.out.println("No Purchase History Found.");

			}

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

}