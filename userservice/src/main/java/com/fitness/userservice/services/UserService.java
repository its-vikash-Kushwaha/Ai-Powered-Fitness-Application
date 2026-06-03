package com.fitness.userservice.services;


import com.fitness.userservice.config.UserMapper;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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

        User savedUser=userRepository.save(user);

        UserResponse userResponse=userMapper.toDto(savedUser);
        return userResponse;

    }

    public UserResponse getUserProfile(String userId) {
        User user=userRepository.findById(userId)
                .orElseThrow(()->new RuntimeException("User not found"));

        return userMapper.toDto(user);
    }

    public List<UserResponse> getAll() {

        List<User> users=userRepository.findAll();
        List<UserResponse> list=users.stream()
                .map(user -> userMapper.toDto(user))
                .toList();
        return list;
    }


    public UserResponse updateProfile(String userId, RegisterRequest request) {

        User user=userRepository.findById(userId)
                .orElseThrow(()->new RuntimeException("User not found"));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPassword(request.getPassword());

        return userMapper.toDto(user);
    }



    public void deleteProfile(String userId) {

        User user=userRepository.findById(userId)
                .orElseThrow(()->new RuntimeException("User not found"));
        userRepository.delete(user);
    }
}
