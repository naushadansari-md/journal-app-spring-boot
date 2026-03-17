package org.luv2code.service;

import org.luv2code.entity.JournalEntry;
import org.luv2code.entity.User;

import java.util.List;

public interface JournalEntryService {

    //void createJournalEntry(JournalEntry journalEntry, String username);

    void createJournalEntry(JournalEntry journalEntry);

    List<JournalEntry> getAllJournalEntry();

    JournalEntry getJournalEntry(String id);

    boolean deleteJournalEntry(String id);

    boolean updateJournalEntry(String id, JournalEntry journalEntry);

}
