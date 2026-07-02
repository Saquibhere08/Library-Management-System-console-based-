package user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import connection.DBConnection;

public class Register {

	public static void registerUser() {

		Scanner sc = new Scanner(System.in);

		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			System.out.println("\n==============================");
			System.out.println("      REGISTER PAGE");
			System.out.println("==============================");

			System.out.println("1. Already Have an Account");
			System.out.println("2. Create New Account");

			System.out.print("\nEnter Your Choice : ");
			int choice = sc.nextInt();
			sc.nextLine();

			if (choice == 1) {

				System.out.println("\nRedirecting To Login Page...");
				Login.loginMenu();

			}

			else if (choice == 2) {

				System.out.print("\nEnter Name : ");
				String name = sc.nextLine();

				System.out.print("Enter Email : ");
				String email = sc.nextLine();

				System.out.print("Enter Phone Number : ");
				String phone = sc.nextLine();

				System.out.print("Create Password : ");
				String password = sc.nextLine();

				con = DBConnection.getConnection();

				// Check Email

				String checkEmail = "SELECT * FROM users WHERE email=?";

				ps = con.prepareStatement(checkEmail);

				ps.setString(1, email);

				rs = ps.executeQuery();

				if (rs.next()) {

					System.out.println("\nEmail Already Registered...");
					return;

				}

				rs.close();
				ps.close();

				// Check Phone Number

				String checkPhone = "SELECT * FROM users WHERE phone=?";

				ps = con.prepareStatement(checkPhone);

				ps.setString(1, phone);

				rs = ps.executeQuery();

				if (rs.next()) {

					System.out.println("\nPhone Number Already Registered...");
					return;

				}

				rs.close();
				ps.close();

				// Insert User

				String insert = "INSERT INTO users(name,email,phone,password) VALUES(?,?,?,?)";

				ps = con.prepareStatement(insert);

				ps.setString(1, name);
				ps.setString(2, email);
				ps.setString(3, phone);
				ps.setString(4, password);

				int row = ps.executeUpdate();

				if (row > 0) {

					System.out.println("\n=================================");
					System.out.println("Account Created Successfully...");
					System.out.println("Please Login...");
					System.out.println("=================================");

				}

			}

			else {

				System.out.println("\nInvalid Choice...");

			}

		}

		catch (Exception e) {

			System.out.println("Exception Occurred...");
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