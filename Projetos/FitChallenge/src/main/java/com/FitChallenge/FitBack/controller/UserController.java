package com.FitChallenge.FitBack.controller;

import com.FitChallenge.FitBack.entities.User;
import com.FitChallenge.FitBack.service.UserServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("v1/users")
public class UserController {

    private UserServices userServices;

    public UserController(UserServices userServices) {
        this.userServices = userServices;
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody CreateUserDTO createUserDTO){
        var userid = userServices.createUser(createUserDTO);
        return ResponseEntity.created(URI.create("v1/users"+ userid.toString())).build();
    }

    @GetMapping("/{userid}")
    public ResponseEntity<User> getUserById(@PathVariable String userid){
        var user = userServices.getUserById(userid);

        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        }else  {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<User>> listUsers(){
        var users = userServices.listUsers();
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{userid}")
    public ResponseEntity<Void> upadateUserById(@PathVariable("userid") String userid,
                                                @RequestBody UpdateUserDTO updateUserDTO){

        userServices.updateUserById(userid, updateUserDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{userid}")
    public ResponseEntity<Void> deleteUserById(@PathVariable("userid") String userid){
        userServices.deleteById(userid);
        return ResponseEntity.noContent().build();
    }
}
