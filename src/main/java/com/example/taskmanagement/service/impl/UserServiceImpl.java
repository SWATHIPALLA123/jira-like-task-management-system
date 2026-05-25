package com.example.taskmanagement.service.impl;

import com.example.taskmanagement.dto.request.UserRequestDto;
import com.example.taskmanagement.dto.response.UserResponseDto;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.enums.UserRole;
import com.example.taskmanagement.exception.DuplicateResourceException;
import com.example.taskmanagement.exception.ResourceNotFoundException;
import com.example.taskmanagement.repository.UserRepository;
import com.example.taskmanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public UserResponseDto createUser(UserRequestDto dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException(
                    "Email already exists");
        }

        User user = modelMapper.map(dto, User.class);

        user.setRole(UserRole.valueOf(dto.getRole()));

        User savedUser = userRepository.save(user);

        return modelMapper.map(
                savedUser,
                UserResponseDto.class
        );
    }

    @Override
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user ->
                        modelMapper.map(
                                user,
                                UserResponseDto.class
                        ))
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        return modelMapper.map(
                user,
                UserResponseDto.class
        );
    }

    @Override
    public UserResponseDto updateUser(
            Long id,
            UserRequestDto dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(UserRole.valueOf(dto.getRole()));

        User updatedUser = userRepository.save(user);

        return modelMapper.map(
                updatedUser,
                UserResponseDto.class
        );
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));

        userRepository.delete(user);
    }
}