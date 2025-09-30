package com.example.journal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.journal.dto.JournalRequestDTO;
import com.example.journal.dto.JournalResponseDTO;
import com.example.journal.service.JournalService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")

public class JournalController {

	@Autowired
	private  JournalService journalService;
	
	@GetMapping("/health-check")
	public String checkHealth() {
		return "Status:OK";
	}
	
	
	// Add the new Entry
	@PostMapping("/add")
	public ResponseEntity<JournalResponseDTO> addNewJournal(@RequestBody JournalRequestDTO journalRequestDTO){
		return ResponseEntity.status(HttpStatus.CREATED).body(journalService.createNewJournal(journalRequestDTO));
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<JournalResponseDTO>> getAllJournalEntries(
			@RequestParam(name = "pageNumber", defaultValue = "0",required = false) Integer pageNumber,
			@RequestParam(name = "pageSize", defaultValue = "20", required = false) Integer pageSize
			){
		return ResponseEntity.status(HttpStatus.OK).body(journalService.getAllJournals(pageNumber, pageSize));
	}
	
	
	@GetMapping("/get/{id}")
	public ResponseEntity<JournalResponseDTO> getJournalById(@PathVariable Long id){
		return ResponseEntity.status(HttpStatus.OK).body(journalService.getJournalById(id));
	}

	@GetMapping("/getByUsername")
	public ResponseEntity<List<JournalResponseDTO>> getJournalByUsername(){
		return ResponseEntity.status(HttpStatus.OK).body(journalService.getJounrnalOfUser());
	}
	
	
	
	
	
	

}
