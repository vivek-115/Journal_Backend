package com.example.journal.service;

import java.time.LocalDateTime;
import java.util.Optional;

import com.example.journal.security.AuthUser;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.journal.dto.LoginResponseDTO;
import com.example.journal.dto.SignUpResponseDTO;
import com.example.journal.dto.UserRequestDTO;
import com.example.journal.entity.User;
import com.example.journal.entity.enums.Role;
import com.example.journal.exceptions.BadRequestException;
import com.example.journal.exceptions.NotFoundException;
import com.example.journal.repo.UserRepo;
import com.example.journal.security.AuthUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {
	
	
	// new to setUp the Filterchaing
	private final UserRepo userRepo;
	private final PasswordEncoder passwordEncoder;
	private final AuthUtil authUtil;
	private final ModelMapper modelMapper;
	private final AuthenticationManager authenticationManager;
	
	public SignUpResponseDTO signUp(UserRequestDTO userRequestDTO) {
		log.info("INSIDE SIGNUP()");
	Optional<User> existingUser=userRepo.findByUsername(userRequestDTO.getUsername());
	
	if(existingUser.isPresent()) {
		throw new BadRequestException("Username is Already Taken");
	}
	
	User user=User.builder()
			.username(userRequestDTO.getUsername())
			.password(passwordEncoder.encode(userRequestDTO.getPassword()))
			.role(Role.USER)
			.createdAt(LocalDateTime.now())
			.build();
	
User savedUser=	userRepo.save(user);
	return modelMapper.map(savedUser, SignUpResponseDTO.class);
					
	}
	
	
	public LoginResponseDTO login(UserRequestDTO userRequestDTO) {
		Authentication authentication=authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(userRequestDTO.getUsername(), userRequestDTO.getPassword())
				);
		
		AuthUser authUser=	(AuthUser) authentication.getPrincipal();// contains username, roles except password for Security Reasons
		User user = authUser.getUser();
		String token=	authUtil.generateAccessToken(user);
	
	LoginResponseDTO loginResponseDTO=LoginResponseDTO.builder()
			.username(user.getUsername())
			.jwtToken(token)
			.build();
	
	return loginResponseDTO;

			
	}
	
	
	
	public User getAuthenticatedUser(){
	String  username=	SecurityContextHolder.getContext().getAuthentication().getName();
	User user=userRepo.findByUsername(username)
			.orElseThrow(()->new NotFoundException("User not Found"));

	return user;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
