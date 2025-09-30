package com.example.journal.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.journal.dto.LoginResponseDTO;
import com.example.journal.dto.SignUpResponseDTO;
import com.example.journal.dto.UserRequestDTO;
import com.example.journal.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class UserController {
	
	private final UserService userService;
	
	@PostMapping("/sign-up")
	public ResponseEntity<SignUpResponseDTO> signUp(@RequestBody UserRequestDTO userRequestDTO){
		return ResponseEntity.status(HttpStatus.OK).body(userService.signUp(userRequestDTO));
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody UserRequestDTO userRequestDTO){
		return ResponseEntity.status(HttpStatus.OK).body(userService.login(userRequestDTO));
	}

}
