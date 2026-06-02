package com.fitness.userservice.services;


import com.fitness.userservice.config.UserMapper;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exist");
        }

        User user=userMapper.toEntity(request);

//        user.setEmail(request.getEmail());
//        user.setFirstName(request.getFirstName());
//        user.setPassword(request.getPassword());
//        user.setLastName(request.getLastName());

        User savedUser=userRepository.save(user);

        UserResponse userResponse=userMapper.toDto(savedUser);
        return userResponse;

    }
}
