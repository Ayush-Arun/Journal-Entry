package com.fall.journalApp.controller;

import com.fall.journalApp.entity.JournalEntry;
import com.fall.journalApp.entity.User;
import com.fall.journalApp.service.JournalEntryService;
import com.fall.journalApp.service.UserServices;
import jakarta.validation.Valid;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserServices userServices;

    @GetMapping("{userName}")
    public ResponseEntity<List<JournalEntry>> getAllUserJournalEntry(@PathVariable String userName){
        User user=userServices.findByUsername(userName);
        List<JournalEntry> all=user.getJournalEntries();
        if(all==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(all, HttpStatus.OK);
    }

    @PostMapping("/{userName}")
    public ResponseEntity<JournalEntry> CreateJournalEntry(@RequestBody @Valid JournalEntry myEntry, @PathVariable String userName){
        return new ResponseEntity<>(journalEntryService.save(myEntry,userName),HttpStatus.CREATED);
    }

    @GetMapping("id/{myId}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId myId){
       return new ResponseEntity<>(journalEntryService.findById(myId),HttpStatus.OK);
    }

    @DeleteMapping("id/{userName}/{myId}")
    public ResponseEntity<Void> deleteJournalEntryById(@PathVariable String userName,@PathVariable ObjectId myId){
        journalEntryService.deleteById(myId,userName);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("id/{userName}/{myId}")
    public ResponseEntity< JournalEntry>
    updateJournalEntryById(@PathVariable ObjectId myId,
                           @Valid @RequestBody JournalEntry myEntry,
                           @PathVariable String userName){
        return new ResponseEntity<>(journalEntryService.update(myId,myEntry,userName),HttpStatus.OK);
    }
}
