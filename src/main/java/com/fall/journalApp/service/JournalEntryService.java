package com.fall.journalApp.service;

import com.fall.journalApp.entity.JournalEntry;
import com.fall.journalApp.entity.User;
import com.fall.journalApp.exception.JournalEntryNotFoundException;
import com.fall.journalApp.repository.JournalEntryRepo;
import com.fall.journalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalEntryService {
    private JournalEntryRepo journalEntryRepo;
    @Autowired
    public void setJournalEntryRepo(JournalEntryRepo journalEntryRepo) {
        this.journalEntryRepo = journalEntryRepo;
    }

    @Autowired
    private UserServices userServices;


    public JournalEntry save(JournalEntry journalEntry, String userName) {
        User user=userServices.findByUsername(userName);
        journalEntry.setDate(LocalDateTime.now());
        JournalEntry saved = journalEntryRepo.save(journalEntry);
        user.getJournalEntries().add(saved);
        userServices.saveUser(user);
        return saved;
    }

    public List<JournalEntry> findAll() {
        return journalEntryRepo.findAll();
    }

    public JournalEntry findById(ObjectId id)  {
        return journalEntryRepo.findById(id).orElseThrow(()->new JournalEntryNotFoundException("Journal entry not found"));
    }

    public void deleteById(ObjectId id,String userName) {
        User user=userServices.findByUsername(userName);
        List<JournalEntry> updatedList = user.getJournalEntries()
                .stream()
                .filter(x -> !x.getId().equals(id)) // keep everything except this id
                .toList(); // or .collect(Collectors.toList())

        user.setJournalEntries(updatedList);
        userServices.saveUser(user);
        journalEntryRepo.deleteById(id);
    }

    public JournalEntry update(ObjectId id, JournalEntry newJournalEntry,String userName) {
        User user=userServices.findByUsername(userName);
        JournalEntry oldJournalEntry = journalEntryRepo.findById(id)
                .orElseThrow(() -> new JournalEntryNotFoundException("Journal entry not found"));

        if (newJournalEntry.getContent() != null) {
            oldJournalEntry.setContent(newJournalEntry.getContent());
        }
        if (newJournalEntry.getTitle() != null) {
            oldJournalEntry.setTitle(newJournalEntry.getTitle());
        }

        return journalEntryRepo.save(oldJournalEntry);
    }

}

