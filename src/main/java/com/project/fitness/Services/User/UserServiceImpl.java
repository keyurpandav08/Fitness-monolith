package com.project.fitness.Services.User;

import com.project.fitness.DTO.LoginRequest;
import com.project.fitness.DTO.UserDto;
import com.project.fitness.Entity.User;
import com.project.fitness.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;



    @Override
    public UserDto CreateUser(User mydata) {
        mydata.setPassword(passwordEncoder.encode(mydata.getPassword()));
        User userentity = userRepository.save(mydata);
        return UserDto.ConvertToDto(userentity);
    }

    @Override
    public List<UserDto> GetUsers() {
        List<User> userentity = userRepository.findAll();
        return userentity.stream().map(UserDto::ConvertToDto).collect(Collectors.toList());
    }



}
