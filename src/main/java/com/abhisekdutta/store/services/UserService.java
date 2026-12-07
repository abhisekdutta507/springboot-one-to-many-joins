package com.abhisekdutta.store.services;

import com.abhisekdutta.store.dtos.UserDto;
import com.abhisekdutta.store.entities.User;
import com.abhisekdutta.store.mappers.UserMapper;
import com.abhisekdutta.store.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDto> findAll() {
        return userRepository.findAll()
            .stream()
            .map(userMapper::from)
            .toList();
    }

    public UserDto findById(Long id) {
        return userRepository.findById(id)
            .map(userMapper::from)
            .orElse(null);
    }
}
