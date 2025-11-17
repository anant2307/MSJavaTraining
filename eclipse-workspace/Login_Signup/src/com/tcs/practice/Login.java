package com.tcs.practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Optional;
import java.util.Scanner;

public class Login {
	
	public static void main(String[] args) throws IOException {
		
		 LoginMethods loginMethod = new UserRegistration();
		 BufferedReader sc = new BufferedReader(new InputStreamReader(System.in));
		 Scanner scanner = new Scanner(System.in);
		 boolean exit = false;
		
		while(!exit) {
			System.out.println("Welcome to Login/SignUp");
			System.out.println("1.SignUp");
			System.out.println("2.Login");
			System.out.println("3.Exit");
			System.out.println("Enter You Choice:");
			
			int choice = scanner.nextInt();
			
			switch(choice) {
			case 1:
			
				System.out.println("Enter Username: ");
				String newUserName = sc.readLine();

				String newPassword = "";
				String confirmPassword = "";
				boolean strongPassword = false;
				while (!strongPassword) {
					System.out.println("Enter Password: ");
					newPassword = sc.readLine();

					loginMethod.passwordStrength(newPassword);

					boolean hasUpper = false;
					boolean hasLower = false;
					boolean hasDigit = false;
					boolean hasSpecial = false;
					final String specialChars = "@#$%^&+=!";

					for (int i = 0; i < newPassword.length(); i++) {
						char ch = newPassword.charAt(i);
						if (ch >= 'A' && ch <= 'Z') hasUpper = true;
						else if (ch >= 'a' && ch <= 'z') hasLower = true;
						else if (ch >= '0' && ch <= '9') hasDigit = true;
						else if (specialChars.indexOf(ch) != -1) hasSpecial = true;
					}

					boolean isLengthSufficient = newPassword.length() >= 8;

					if (hasUpper && hasLower && hasDigit && hasSpecial && isLengthSufficient) {
						strongPassword = true;
					} else {
						System.out.println("Your password is not strong enough. Please try again.\n");
					}
				}
				boolean flag = true;
				while(flag) {
					System.out.println("Confirm Your Password");
					confirmPassword = sc.readLine();
					
					if(!newPassword.equals(confirmPassword)) {
						System.err.println("Password did not match please try again\n");
						continue;
					}else {
						flag = false;
					}
				}
			

				boolean locked = false;
				User user = new User(newUserName, newPassword, locked);

				if (!loginMethod.isPresent(newUserName)) {
					loginMethod.signUp(user);
				} else {
					System.out.println("Username is already present");
				}
				break;
			case 2:
					System.out.println("Enter Username");
					String username = sc.readLine();
					int count = 0;
					boolean success = false;
					while(count < 3 && !success) {
						System.out.println("Enter Password");
						String password = sc.readLine();
						Optional<User> validate = loginMethod.userValidation(username, password);
						if(validate.isPresent()) {
							System.out.println("Login Successful!");
							success = true;
						} else {
							count++;
							System.out.println("Login failed. Attempt " + count + " of 3.");

							if(count == 3) {
								System.out.println("Account locked after 3 failed attempts.");
								System.out.println("Exiting system...");
								System.exit(0);
							}
						}
					}
					
				
				break;
			case 3:
				System.out.println("System exit successfull");
				System.exit(0);
			default:
				System.out.println("Invalid choice");
			}
		}
		
	}
}
