package com.it.shortlink.controller;

import com.it.shortlink.ExceptionHandler.UserNotFoundException;
import com.it.shortlink.entity.User;
import com.it.shortlink.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    public UserController() {
    }

    @GetMapping("/{id}")
    public ResponseEntity<User>getUser(@PathVariable long id){
        User user = userService.getById(id);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<User> postUser(@RequestBody User user){
        User save = userService.save(user);
        return new ResponseEntity<>(save, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<User> updateUser(@RequestBody User user){
        User save = userService.updateUser(user);
        return new ResponseEntity<>(save, HttpStatus.RESET_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<Integer> deleteUser(@RequestBody User user){
        Integer i = userService.deleteById(user.getId());
        return new ResponseEntity<>(i, HttpStatus.NO_CONTENT);

    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> localExceptionHandler(){
        return new ResponseEntity<>("localExceptionHandler", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
