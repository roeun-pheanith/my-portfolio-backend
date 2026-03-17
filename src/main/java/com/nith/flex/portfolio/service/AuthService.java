package com.nith.flex.portfolio.service;

import com.nith.flex.portfolio.helper.SigninRequest;
import com.nith.flex.portfolio.helper.SignupRequest;

public interface AuthService {
	String createUser(SignupRequest signupRequest);

	String authenticateUser(SigninRequest signinRequest);
	
}
