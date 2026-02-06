package com.fall.journalApp.controller;

import com.fall.journalApp.entity.User;
import com.fall.journalApp.service.UserServices;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private final UserServices userServices;
    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }
    @GetMapping
    public ResponseEntity<List<User> > findAll() {
        return new ResponseEntity<>(userServices.findAll(), HttpStatus.OK) ;
    }

    @PostMapping
    public ResponseEntity<User> save(@RequestBody User user) {
        return new ResponseEntity<>(userServices.save(user), HttpStatus.CREATED) ;
    }

    @GetMapping("/id/{username}")
    public ResponseEntity<User> findById(@PathVariable("username") String username) {
        return new ResponseEntity<>(userServices.findByUsername(username), HttpStatus.OK) ;
    }


    @PutMapping("/{username}")
    public ResponseEntity<User> update(@PathVariable String username, @RequestBody User user) {
        return new ResponseEntity<>(userServices.update(username, user), HttpStatus.OK);
    }


    @DeleteMapping("/id/{username}")
    public ResponseEntity<Void> delete(@PathVariable("username") String username) {
        userServices.deleteByUsername(username);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT) ;
    }
}
