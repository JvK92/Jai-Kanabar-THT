package org.jai.kanabar.tech.home.service;

import lombok.RequiredArgsConstructor;
import org.jai.kanabar.tech.home.mapper.UserMapper;
import org.jai.kanabar.tech.home.model.dto.CreateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UserResponse;
import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.jai.kanabar.tech.home.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper; // Inject the mapper

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        String userId = "usr-" + UUID.randomUUID().toString().replace("-", "").substring(0, 10);

        UserEntity entity = userMapper.toEntity(request, userId);

        UserEntity savedUser = userRepository.save(entity);
        
        return userMapper.toResponse(savedUser);
    }

}
