package com.example.journal.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDTO {

	private String username;
	private String jwtToken;
}
