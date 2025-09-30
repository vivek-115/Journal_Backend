package com.example.journal.dto;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class JournalResponseDTO {
	
	
	private Long id;
	private String title;
	
	
	private String description;
	
	
	private Integer likes=0;
	private LocalDate createDate;
	private String authorName;  // This should come from the User's tables username

}
