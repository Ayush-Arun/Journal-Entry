package com.fall.journalApp.service;

import com.fall.journalApp.entity.JournalEntry;
import com.fall.journalApp.entity.User;
import com.fall.journalApp.exception.JournalEntryNotFoundException;
import com.fall.journalApp.exception.UserEntryNotFoundException;
import com.fall.journalApp.exception.UserNameAlreadyExistException;
import com.fall.journalApp.repository.UserRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServices {
    @Autowired
    private final UserRepo userRepo;
    public UserServices(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
    public User save(User newUser) {
        if(userRepo.findByUsername(newUser.getUsername()).isPresent()){
            throw new UserNameAlreadyExistException("Username already exists");
        }
        return userRepo.save(newUser);
    }
    public User saveUser(User user) {
        return userRepo.save(user);
    }


    public List<User> findAll() {
        return userRepo.findAll();
    }

    public User findByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new UserEntryNotFoundException("User entry not found"));
    }

    public void deleteByUsername(String username) {
        if (!userRepo.existsByUsername(username)) {
            throw new UserEntryNotFoundException("User entry not found");
        }
        userRepo.deleteByUsername(username);
    }

    public User update(String currentUsername, User newUser) {
        User oldUser = userRepo.findByUsername(currentUsername)
                .orElseThrow(() -> new UserEntryNotFoundException("User entry not found"));

        if (newUser.getPassword() != null) {
            oldUser.setPassword(newUser.getPassword());
        }

        if (newUser.getUsername() != null) {
            oldUser.setUsername(newUser.getUsername());
        }

        return userRepo.save(oldUser);
    }

}
