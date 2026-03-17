package org.luv2code.controller;

import org.luv2code.entity.JournalEntry;
import org.luv2code.service.JournalEntryService;
import org.luv2code.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<String> createEntry(@RequestBody JournalEntry journalEntry) {
        try {
            journalEntryService.createJournalEntry(journalEntry);
            return new ResponseEntity<>("Entry has been created", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        }
    }

    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAllJournalEntry() {
        List<JournalEntry> allJournalEntry = journalEntryService.getAllJournalEntry();
        if (allJournalEntry != null && !allJournalEntry.isEmpty()) {
            return new ResponseEntity<>(allJournalEntry, HttpStatus.OK);
        } else return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<JournalEntry> getJournalEntry(@PathVariable String id) {
        JournalEntry journalEntry = journalEntryService.getJournalEntry(id);
        if (journalEntry != null) {
            return new ResponseEntity<>(journalEntry, HttpStatus.OK);
        } else return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJournalEntry(@PathVariable String id) {
        boolean removedEntry = journalEntryService.deleteJournalEntry(id);
        if (removedEntry) {
            return new ResponseEntity<>("JournalEntry deleted successfully", HttpStatus.OK);
        } else return new ResponseEntity<>("JournalEntry not found", HttpStatus.NOT_FOUND);

    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateJournalEntry(@PathVariable String id, @RequestBody JournalEntry journalEntry) {
        boolean updatedJournalEntry = journalEntryService.updateJournalEntry(id, journalEntry);
        if (updatedJournalEntry) {
            return new ResponseEntity<>("JournalEntry updated successfully", HttpStatus.OK);
        } else return new ResponseEntity<>("JournalEntry not found", HttpStatus.NOT_FOUND);


    }
}


