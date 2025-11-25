package com.FitChallenge.FitBack.service;

import com.FitChallenge.FitBack.controller.CreateUserDTO;
import com.FitChallenge.FitBack.controller.UpdateUserDTO;
import com.FitChallenge.FitBack.entities.User;
import com.FitChallenge.FitBack.repository.UserRepository;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
    public class UserServices {

    private UserRepository userRepository;

    public UserServices(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UUID createUser(CreateUserDTO createUserDTO){
        User user = User.builder()
                .username(createUserDTO.username())
                .email(createUserDTO.email())
                .password(createUserDTO.password())
                .build();

        var userSaved= userRepository.save(user);

        return userSaved.getUserid();
    }

    public Optional<User>  getUserById(String userId){
        return userRepository.findById(UUID.fromString(userId));
    }
    public List<User> listUsers(){
        return userRepository.findAll();
    }

    public void updateUserById(String userid,
            UpdateUserDTO updateUserDTO){
        var id = UUID.fromString(userid);

        var userEntity = userRepository.findById(id);
        if (userEntity.isPresent()){
            var user = userEntity.get();

            if (updateUserDTO.username() !=null){
               user.setUsername(updateUserDTO.username());
            }
            if (updateUserDTO.password() !=null){
               user.setPassword(updateUserDTO.password());
            }
            userRepository.save(user);
        }
    }



    public void deleteById(String userid){
        var id = UUID.fromString(userid);

        var userExists = userRepository.existsById(id);
        if (userExists){
            userRepository.deleteById(id);
        }
    }

}
