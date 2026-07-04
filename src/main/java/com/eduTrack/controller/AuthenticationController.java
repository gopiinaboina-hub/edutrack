package com.eduTrack.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eduTrack.dto.AuthResponse;
import com.eduTrack.services.AuthenticationService;
import com.eduTrack.util.CryptoUtil;

@CrossOrigin(origins = "*") // Allow all origins (for testing)
@RequestMapping("/auth")
@RestController
public class AuthenticationController {

	private final AuthenticationService authenticationService;

	public AuthenticationController(AuthenticationService authenticationService) {
		this.authenticationService = authenticationService;
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@RequestParam String username, @RequestParam String password)
			throws Exception {

		username = CryptoUtil.decrypts(username);
		password = CryptoUtil.decrypts(password);

		AuthResponse response = authenticationService.authenticate(username, password);
		return ResponseEntity.ok(response);
	}

}
