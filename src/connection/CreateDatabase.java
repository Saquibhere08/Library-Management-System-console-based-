package connection;

import java.sql.Connection;
import java.sql.Statement;

public class CreateDatabase {

	public static void main(String[] args) {

		Connection con = null;
		Statement s = null;

		try {

			con = DBConnection.getConnection();

			s = con.createStatement();

			String userTable = "CREATE TABLE IF NOT EXISTS users("
					+ "user_id INT PRIMARY KEY AUTO_INCREMENT,"
					+ "name VARCHAR(100),"
					+ "email VARCHAR(100) UNIQUE,"
					+ "phone VARCHAR(15) UNIQUE,"
					+ "password VARCHAR(100))";

			String bookTable = "CREATE TABLE IF NOT EXISTS books("
					+ "book_id INT PRIMARY KEY,"
					+ "book_name VARCHAR(100),"
					+ "author VARCHAR(100),"
					+ "category VARCHAR(50),"
					+ "price DOUBLE,"
					+ "quantity INT)";

			String purchaseTable = "CREATE TABLE IF NOT EXISTS purchase_history("
					+ "purchase_id INT PRIMARY KEY AUTO_INCREMENT,"
					+ "user_id INT,"
					+ "book_id INT,"
					+ "purchase_date DATE,"
					+ "FOREIGN KEY(user_id) REFERENCES users(user_id),"
					+ "FOREIGN KEY(book_id) REFERENCES books(book_id))";

			s.executeUpdate(userTable);
			s.executeUpdate(bookTable);
			s.executeUpdate(purchaseTable);

			System.out.println("================================");
			System.out.println("Tables Created Successfully...");
			System.out.println("================================");

		} catch (Exception e) {

			System.out.println("Exception Occurred...");
			e.printStackTrace();

		} finally {

			try {

				if (s != null) {
					s.close();
				}

				if (con != null) {
					con.close();
				}

			} catch (Exception e) {

				e.printStackTrace();
			}

		}

	}

}