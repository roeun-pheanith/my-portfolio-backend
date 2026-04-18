package com.nith.flex.portfolio.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nith.flex.portfolio.helper.SigninRequest;
import com.nith.flex.portfolio.helper.SignupRequest;
import com.nith.flex.portfolio.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
	
	private final AuthService authService;

	@PostMapping("/signin")
	public ResponseEntity<?> signin(@RequestBody SigninRequest signinRequest) {
		String token = authService.authenticateUser(signinRequest);
		HttpHeaders authHeader = new HttpHeaders();
		authHeader.set("Access-Control-Allow-Headers", "Authorization");
		authHeader.set("Authorization", "Bearer " + token);
		return ResponseEntity.ok().headers(authHeader).build();
	}
	
	@PostMapping("/signup")
	public ResponseEntity<?> signup(@RequestBody SignupRequest signupRequest){
		String jwt = authService.createUser(signupRequest);
		HttpHeaders responseHeader = new HttpHeaders();
		responseHeader.set("Authorization", "Bearer " + jwt);
		responseHeader.set("Access-Control-Allow-Headers", "Authorization");
		return ResponseEntity.ok().headers(responseHeader).build();
	}

}
