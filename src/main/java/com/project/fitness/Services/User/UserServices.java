package com.project.fitness.Services.User;

import com.project.fitness.DTO.LoginRequest;
import com.project.fitness.DTO.UserDto;
import com.project.fitness.Entity.User;

import java.util.List;

public interface UserServices {
    UserDto CreateUser(User mydata);

    List<UserDto> GetUsers();

}
