package org.luv2code.service;

import org.luv2code.entity.JournalEntry;
import org.luv2code.entity.User;
import org.luv2code.repository.JournalEntryRepository;
import org.luv2code.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JournalEntryServiceImpl implements JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @Override
    @Transactional
    public void createJournalEntry(JournalEntry journalEntry) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username);
            journalEntry.setLocalDateTime(LocalDateTime.now());
            JournalEntry saved = journalEntryRepository.save(journalEntry);
            user.getJournalEntries().add(saved);
            userService.createUser(user);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occurred while saving the entry:" + e);
        }
    }

 /*   @Override
    public void createJournalEntry(JournalEntry journalEntry) {
        try {
            journalEntryRepository.save(journalEntry);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/

    @Override
    public List<JournalEntry> getAllJournalEntry() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        List<JournalEntry> allEntry = user.getJournalEntries();
        return allEntry;
    }

    @Override
    public JournalEntry getJournalEntry(String id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());
        JournalEntry journalEntry = null;
        if (!collect.isEmpty()) {
            Optional<JournalEntry> entry = journalEntryRepository.findById(id);
            if (entry.isPresent()) {
                journalEntry = entry.get();

            } else throw new RuntimeException("Entries does not found");
        }
        return journalEntry;
    }

    @Transactional
    @Override
    public boolean deleteJournalEntry(String id) {
        boolean removedEntry = false;
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            User user = userRepository.findByUsername(username);
            removedEntry = user.getJournalEntries().removeIf(e -> e.getId().equals(id));
            if (removedEntry) {
                userService.createUser(user);
                journalEntryRepository.deleteById(id);
            }
        } catch (Exception e) {
            throw new RuntimeException("An error occurred while saving the entry:" + e);
        }
        return removedEntry;
    }


    @Transactional
    @Override
    public boolean updateJournalEntry(String id, JournalEntry journalEntry) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username);
        List<JournalEntry> collect = user.getJournalEntries().stream().filter(x -> x.getId().equals(id)).collect(Collectors.toList());
        if (!collect.isEmpty()) {
            Optional<JournalEntry> oldEntry = journalEntryRepository.findById(id);
            if (oldEntry.isPresent()) {
                JournalEntry entry = oldEntry.get();
                entry.setTitle(journalEntry.getTitle());
                entry.setContent(journalEntry.getContent());
                journalEntryRepository.save(entry);
            }
        }
        return true;
    }
}
