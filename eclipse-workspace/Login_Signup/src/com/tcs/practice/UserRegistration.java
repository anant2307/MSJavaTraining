package com.tcs.practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRegistration implements LoginMethods {
	
	User user = new User();
	private List<User> users = new ArrayList<>();
	
	@Override
	public void signUp(User user) {
		users.add(user);
		System.out.println("User Registered: "+ user.getUsername());
	}

	@Override
	public void passwordStrength(String password) {
		boolean hasUpper = false;
		boolean hasLower = false;
		boolean hasDigit = false;
		boolean hasSpecial = false;

		String specialChars = "@#$%^&+=!";

		for (int i = 0; i < password.length(); i++) {
			char ch = password.charAt(i);

			if (!hasUpper && ch >= 'A' && ch <= 'Z') {
				hasUpper = true;
			} else if (!hasLower && ch >= 'a' && ch <= 'z') {
				hasLower = true;
			} else if (!hasDigit && ch >= '0' && ch <= '9') {
				hasDigit = true;
			} else if (!hasSpecial && specialChars.indexOf(ch) != -1) {
				hasSpecial = true;
			}
		}

		boolean isLengthSufficient = password.length() >= 8;

		System.out.println("Password Analysis:");
		System.out.println("------------------");
		System.out.println("Contains Uppercase: " + hasUpper);
		System.out.println("Contains Lowercase: " + hasLower);
		System.out.println("Contains Digit: " + hasDigit);
		System.out.println("Contains Special Character: " + hasSpecial);
		System.out.println("Length ≥ 8: " + isLengthSufficient);

		if (hasUpper && hasLower && hasDigit && hasSpecial && isLengthSufficient) {
			System.out.println("Password is STRONG.");
		} else if ((hasUpper || hasLower) && hasDigit && isLengthSufficient) {
			System.out.println("Password is MEDIUM.");
			System.out.println("Tip: Add special characters and mix cases to make it stronger.");
		} else {
			System.out.println("Password is WEAK.");
			System.out.println("Tips to improve:");
			if (!hasUpper) System.out.println("- Add at least one uppercase letter.");
			if (!hasLower) System.out.println("- Add at least one lowercase letter.");
			if (!hasDigit) System.out.println("- Add at least one number.");
			if (!hasSpecial) System.out.println("- Add at least one special character (" + specialChars + ").");
			if (!isLengthSufficient) System.out.println("- Make it at least 8 characters long.");
		}
	}


	@Override
	public Optional<User> userValidation(String username, String password) {

         Optional<User> validatedUser = users.stream()
        		 						.filter(user -> user.getUsername().equals(username)
        		 						&& user.getPassword().equals(password)
        		 						&& !user.isLocked())
        		 						.findFirst();
         return validatedUser;
	}
	
	@Override
	public boolean isPresent(String userName) {
		boolean flag = false;
		for(int i = 0; i < users.size(); i++) {
			if(users.get(i).getUsername().equals(userName)) {
				flag = true;
				break;
			}
		}
		return flag;
	}
	

}
