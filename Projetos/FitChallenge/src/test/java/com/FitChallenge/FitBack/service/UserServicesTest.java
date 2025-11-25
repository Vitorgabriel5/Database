package com.FitChallenge.FitBack.service;

import com.FitChallenge.FitBack.controller.CreateUserDTO;
import com.FitChallenge.FitBack.controller.UpdateUserDTO;
import com.FitChallenge.FitBack.entities.User;
import com.FitChallenge.FitBack.repository.UserRepository;
import org.checkerframework.checker.units.qual.A;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServicesTest {

    @Mock
    private UserRepository userRepository;

    @Captor
    private ArgumentCaptor<User> UserArgumentCaptor;
    @Captor
    private ArgumentCaptor<UUID> UUIDArgumentCaptor;

    @InjectMocks
    private UserServices userServices;

    @Nested
    class CreateUser {
        @Test
        @DisplayName("Should create a user with success")
        void shouldCreateUserWithSuccess() {
            var user = new User(
                    UUID.randomUUID(),
                    "username",
                    "email@email.com",
                    "password",
                    Instant.now(),
                    null
            );
            doReturn(user).when(userRepository).save(UserArgumentCaptor.capture());
            var input = new CreateUserDTO(
                    "username",
                    "email",
                    "password"
            );

            var output = userServices.createUser(input);

            assertNotNull(output);
            var userCaptured = UserArgumentCaptor.getValue();
            assertEquals(input.username(),userCaptured.getUsername());
            assertEquals(input.email(),userCaptured.getEmail());
            assertEquals(input.password(),userCaptured.getPassword());

        }
        @Test
        @DisplayName("Should throw exception when error occurs")
        void shouldThrowAnExceptionWhenErrorOccurs() {

            doThrow(new RuntimeException()).when(userRepository).save(any());
            var input = new CreateUserDTO(
                    "username",
                    "email",
                    "password"
            );

            assertThrows(RuntimeException.class,()-> userServices.createUser(input));


        }
    }

    @Nested
    class getUserById {

        @Test
        @DisplayName("Should get user by id with success when optional is present")
        void shouldGetUserByIdWithSuccessWhenOptionalIsPresent() {
            var user = new User(
                    UUID.randomUUID(),
                    "username",
                    "email@email.com",
                    "password",
                    Instant.now(),
                    null
            );
            doReturn(Optional.of(user)).when(userRepository).findById(UUIDArgumentCaptor.capture());

           var output =  userServices.getUserById(user.getUserid().toString());

           assertNotNull(output.isPresent());
           assertEquals(user.getUserid(),UUIDArgumentCaptor.getValue());
        }
        @Test
        @DisplayName("Should get user by id with success when optional is empty")
        void shouldGetUserByIdWithSuccessWhenOptionalIsEmpty() {
            var userid = UUID.randomUUID();
            doReturn(Optional.empty()).when(userRepository).findById(UUIDArgumentCaptor.capture());

            var output =  userServices.getUserById(userid.toString());

            assertNotNull(output.isPresent());
            assertEquals(userid,UUIDArgumentCaptor.getValue());
        }
    }
    @Nested
    class listUsers {
        @Test
        @DisplayName("Should return all users with success")
        void shouldReturnAllUsersWithSuccess() {
            var user = new User(
                    UUID.randomUUID(),
                    "username",
                    "email@email.com",
                    "password",
                    Instant.now(),
                    null
            );
            var userList = List.of(user);
            doReturn(List.of(user))
                    .when(userRepository)
                    .findAll();
            var output = userServices.listUsers();

            assertNotNull(output);
            assertEquals(userList.size(),output.size());
        }
    }
    @Nested
    class updateUserById{

        @Test
        @DisplayName("Should get user by id when user exists and username and password is filled")
        void shouldGetUserByIdWhenUserExistsAndUsernameAndPasswordIsFilled() {

            var uppdateUserDTO = new UpdateUserDTO(
                    "newUsername",
                    "newPassword"
            );

            var user = new User(

                    UUID.randomUUID(),
                    "username",
                    "email@email.com",
                    "password",
                    Instant.now(),
                    null
            );
            doReturn(Optional.of(user))
                    .when(userRepository)
                    .findById(UUIDArgumentCaptor.capture());
            doReturn(user)
                    .when(userRepository)
                    .save(UserArgumentCaptor.capture());

            userServices.updateUserById(user.getUserid().toString(), uppdateUserDTO);

            assertEquals(user.getUserid(),UUIDArgumentCaptor.getValue());

            var userCaptured = UserArgumentCaptor.getValue();

            assertEquals(uppdateUserDTO.username(),userCaptured.getUsername());
            assertEquals(uppdateUserDTO.password(),userCaptured.getPassword());

            verify(userRepository,times(1))
                    .findById(UUIDArgumentCaptor.getValue());
            verify(userRepository,times(1))
                    .save(user);
        }
        @Test
        @DisplayName("Should not user by id when user not exists ")
        void shouldNotUserByIdWhenUserNotExists() {

            var uppdateUserDTO = new UpdateUserDTO(
                    "newUsername",
                    "newPassword"
            );
            var userid = UUID.randomUUID();
            doReturn(Optional.empty())
                    .when(userRepository)
                    .findById(UUIDArgumentCaptor.capture());


            userServices.updateUserById(userid.toString(), uppdateUserDTO);

            assertEquals(userid,UUIDArgumentCaptor.getValue());

            verify(userRepository,times(1))
                    .findById(UUIDArgumentCaptor.getValue());
            verify(userRepository,times(0))
                    .save(any());
        }
    }
    @Nested
    class DeleteUser {
        @Test
        @DisplayName("Should delete user with success when user exist")
        void  shouldDeleteUserWithSuccessWhenUserExist() {

            doReturn(true)
                    .when(userRepository)
                    .existsById(UUIDArgumentCaptor.capture());

            doNothing()
                    .when(userRepository)
                    .deleteById(UUIDArgumentCaptor.capture());

            var userid = UUID.randomUUID();

            userServices.deleteById(userid.toString());

            var idList = UUIDArgumentCaptor.getAllValues();
            assertEquals(userid,idList.get(0));
            assertEquals(userid,idList.get(1));

            verify(userRepository, times(1)).existsById(idList.get(0));
            verify(userRepository, times(1)).deleteById(idList.get(1));
        }
        @Test
        @DisplayName("Should not delete user when user NOT exist")
        void shouldNotDeleteUserWhenUserNotexist() {

            doReturn(false)
                    .when(userRepository)
                    .existsById(UUIDArgumentCaptor.capture());

            var userid = UUID.randomUUID();

            userServices.deleteById(userid.toString());

            assertEquals(userid,UUIDArgumentCaptor.getValue());

            verify(userRepository, times(1))
                    .existsById(UUIDArgumentCaptor.getValue());

            verify(userRepository, times(0)).deleteById(any());
        }
    }

}