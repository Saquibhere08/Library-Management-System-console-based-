package books;

import java.sql.Connection;
import java.sql.PreparedStatement;

import connection.DBConnection;

public class InsertBooks {

	public static void main(String[] args) {

		Connection con = null;
		PreparedStatement ps = null;

		try {

			con = DBConnection.getConnection();

			String query = "INSERT INTO books VALUES(?,?,?,?,?,?)";

			ps = con.prepareStatement(query);

			// Book 1
			ps.setInt(1, 101);
			ps.setString(2, "Java Programming");
			ps.setString(3, "James Gosling");
			ps.setString(4, "Programming");
			ps.setDouble(5, 550);
			ps.setInt(6, 10);
			ps.addBatch();

			// Book 2
			ps.setInt(1, 102);
			ps.setString(2, "Python Programming");
			ps.setString(3, "Guido Van Rossum");
			ps.setString(4, "Programming");
			ps.setDouble(5, 600);
			ps.setInt(6, 8);
			ps.addBatch();

			// Book 3
			ps.setInt(1, 103);
			ps.setString(2, "Data Structures");
			ps.setString(3, "Mark Allen");
			ps.setString(4, "Computer Science");
			ps.setDouble(5, 700);
			ps.setInt(6, 12);
			ps.addBatch();

			// Book 4
			ps.setInt(1, 104);
			ps.setString(2, "Operating System");
			ps.setString(3, "Galvin");
			ps.setString(4, "Computer Science");
			ps.setDouble(5, 800);
			ps.setInt(6, 5);
			ps.addBatch();

			// Book 5
			ps.setInt(1, 105);
			ps.setString(2, "Database Management");
			ps.setString(3, "Korth");
			ps.setString(4, "Database");
			ps.setDouble(5, 650);
			ps.setInt(6, 7);
			ps.addBatch();

			ps.executeBatch();

			System.out.println("Books Inserted Successfully...");

		} catch (Exception e) {

			System.out.println("Exception Occurred...");
			e.printStackTrace();

		} finally {

			try {

				if (ps != null)
					ps.close();

				if (con != null)
					con.close();

			} catch (Exception e) {

				e.printStackTrace();
			}
		}
	}
}