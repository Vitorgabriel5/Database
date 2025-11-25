package com.usersregister.registers.services;

import com.usersregister.registers.model.UserModel;
import com.usersregister.registers.repository.UserRepositor;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    final UserRepositor userRepositor;

    public UserService(UserRepositor userRepositor) {
        this.userRepositor = userRepositor;
    }

    public void saveUser(UserModel user) {
        userRepositor.saveAndFlush(user);
    }
    public void searchUserByEmail(String email){
        return userRepositor.findByEmail(email).orElseThrow(
                ()->
        )
    }
}
