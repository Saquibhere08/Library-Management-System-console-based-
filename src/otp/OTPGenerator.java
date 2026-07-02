package otp;

import java.util.Random;
import java.util.Scanner;

public class OTPGenerator {

	public static void generateOTP() {

		Random r = new Random();

		int otp = 100000 + r.nextInt(900000);

		System.out.println("\nGenerated OTP : " + otp);

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter OTP : ");

		int userOTP = sc.nextInt();

		if(userOTP == otp) {

			System.out.println("\n================================");
			System.out.println("OTP Verified Successfully...");
			System.out.println("Login Successful...");
			System.out.println("================================");

			// Dashboard will be called later

		}
		else {

			System.out.println("\nInvalid OTP.");

		}

	}

}