package user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import books.BookManager;

import connection.DBConnection;
import otp.OTPGenerator;

public class Login {

	public static void loginMenu() {

		Scanner sc = new Scanner(System.in);

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			System.out.println("\n==============================");
			System.out.println("        LOGIN PAGE");
			System.out.println("==============================");

			System.out.println("1. Login With Email");
			System.out.println("2. Login With Phone Number");
			System.out.println("3. Back");

			System.out.print("\nEnter Your Choice : ");
			int choice = sc.nextInt();
			sc.nextLine();

			switch(choice) {

			case 1:

				System.out.print("\nEnter Email : ");
				String email = sc.nextLine();

				System.out.print("Enter Password : ");
				String password = sc.nextLine();

				con = DBConnection.getConnection();

				String query = "SELECT * FROM users WHERE email=? AND password=?";

				ps = con.prepareStatement(query);

				ps.setString(1, email);
				ps.setString(2, password);

				rs = ps.executeQuery();

				if(rs.next()) {

					System.out.println("\n================================");
					System.out.println("Login Successful...");
					System.out.println("================================");
					BookManager.userMenu(rs.getInt("user_id"),rs.getString("name"));

					

				}
				else {

					System.out.println("\nInvalid Email or Password.");

				}

				break;

			case 2:

				System.out.print("\nEnter Phone Number : ");
				String phone = sc.nextLine();

				con = DBConnection.getConnection();

				query = "SELECT * FROM users WHERE phone=?";

				ps = con.prepareStatement(query);

				ps.setString(1, phone);

				rs = ps.executeQuery();

				if(rs.next()) {

					System.out.println("\nPhone Number Verified.");

					OTPGenerator.generateOTP();

				}
				else {

					System.out.println("\nPhone Number Not Registered.");

				}

				break;

			case 3:

				System.out.println("\nReturning To Main Menu...");
				break;

			default:

				System.out.println("\nInvalid Choice.");

			}

		}

		catch(Exception e) {

			e.printStackTrace();

		}

		finally {

			try {

				if(rs != null)
					rs.close();

				if(ps != null)
					ps.close();

				if(con != null)
					con.close();

			}

			catch(Exception e) {

				e.printStackTrace();

			}

		}

	}

}