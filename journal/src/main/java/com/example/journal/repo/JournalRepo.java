package com.example.journal.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.journal.entity.Journal;

@Repository
public interface JournalRepo extends JpaRepository<Journal, Long> {

}
