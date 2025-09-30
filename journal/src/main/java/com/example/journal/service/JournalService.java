package com.example.journal.service;


import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import com.example.journal.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.journal.dto.JournalRequestDTO;
import com.example.journal.dto.JournalResponseDTO;
import com.example.journal.entity.Journal;
import com.example.journal.exceptions.NotFoundException;
import com.example.journal.repo.JournalRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JournalService {
	
	private final JournalRepo journalRepo;
	private final ModelMapper modelMapper;
	private final UserService userService;
	
	
	public JournalResponseDTO createNewJournal(JournalRequestDTO journalRequest) {
	User user= userService.getAuthenticatedUser();
		Journal journal=Journal.builder()
					.title(journalRequest.getTitle())
					.description(journalRequest.getDescription())
					.likes(0)
					.createDate(LocalDate.now())
			     	.user(user)
					.build();
		
		Journal savedJournal=journalRepo.save(journal);
	JournalResponseDTO journalResponseDTO=	modelMapper.map(savedJournal,JournalResponseDTO.class);
	journalResponseDTO.setAuthorName(savedJournal.getUser().getUsername());
		return journalResponseDTO;
		
	}
	
	public List<JournalResponseDTO> getAllJournals(Integer pageNumber, Integer pageSize){
	    Pageable pageDetails=	PageRequest.of(pageNumber, pageSize);
		Page<Journal> journalPage=	journalRepo.findAll(pageDetails);
		List<Journal> listOfJournals=	journalPage.getContent();
		List<JournalResponseDTO> ListOfJournalResponseDTO=	
				listOfJournals.stream().map(journal->{
				JournalResponseDTO journalResponseDTO=	modelMapper.map(journal, JournalResponseDTO.class);
				journalResponseDTO.setAuthorName(journal.getUser().getUsername());
				return journalResponseDTO;
				}).collect(Collectors.toList());
		return ListOfJournalResponseDTO;
	}

	public JournalResponseDTO getJournalById(Long id) {
		Journal journal=	journalRepo.findById(id).orElseThrow(()->new NotFoundException("Article Not Found"));
		return modelMapper.map(journal, JournalResponseDTO.class);
	}

	public List<JournalResponseDTO> getJounrnalOfUser(){
		User authenticatedUser = userService.getAuthenticatedUser();
		List<Journal> listOfJournalEntries = authenticatedUser.getListOfJournalEntries();
		List<JournalResponseDTO> collect = listOfJournalEntries.stream().map(journal -> {
		JournalResponseDTO journalResponseDTO=	modelMapper.map(journal, JournalResponseDTO.class);
		journalResponseDTO.setAuthorName(journal.getUser().getUsername());
		return journalResponseDTO;
				}).collect(Collectors.toList());

		return collect;

	}
	
	
	

}
