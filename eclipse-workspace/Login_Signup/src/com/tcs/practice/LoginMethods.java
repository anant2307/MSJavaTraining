package com.tcs.practice;

import java.util.Optional;

public interface LoginMethods {
	
	public abstract void signUp(User user);
	public abstract void passwordStrength(String password);
	public abstract Optional<User> userValidation(String username, String password);
	public abstract boolean isPresent(String userName);
	
	
}
