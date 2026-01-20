package com.project.fitness.DTO;


import com.project.fitness.Entity.User;
import com.project.fitness.Enums.User_Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private LocalDateTime created_at;

    @Enumerated(EnumType.STRING)
    private User_Role role = User_Role.User;

    public static UserDto ConvertToDto(User enitytys){
        UserDto userDto = new UserDto();
        userDto.setId(enitytys.getId());
        userDto.setFirstname(enitytys.getFirstname());
        userDto.setLastname(enitytys.getLastname());
        userDto.setEmail(enitytys.getEmail());
        userDto.setCreated_at(enitytys.getCreated_at());
        return userDto;
    }
}

