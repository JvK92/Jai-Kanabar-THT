package org.jai.kanabar.tech.home.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.jai.kanabar.tech.home.exception.ForbiddenException;
import org.jai.kanabar.tech.home.mapper.UserMapper;
import org.jai.kanabar.tech.home.model.dto.CreateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UpdateUserRequest;
import org.jai.kanabar.tech.home.model.dto.UserResponse;
import org.jai.kanabar.tech.home.model.entity.AddressEntity;
import org.jai.kanabar.tech.home.model.entity.UserEntity;
import org.jai.kanabar.tech.home.repository.UserRepository;
import org.jai.kanabar.tech.home.util.BeanCopyUtils;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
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

    public Optional<UserResponse> getUser(String requestorId, String userId) {
        if (!requestorId.equals(userId)) {
            throw new ForbiddenException("User is not authorized to view other users");
        }

        return userRepository.findById(userId).map(userMapper::toResponse);
    }

    @Transactional
    public Optional<UserResponse> updateUser(String requestorId, String userId, UpdateUserRequest request) {

        if (!requestorId.equals(userId)) {
            throw new ForbiddenException("You can only update your own profile");
        }

        return userRepository.findById(userId).map(user -> {

            // 1. The Magic Line: Copies name, email, phone, etc. ONLY if they are not null
            BeanCopyUtils.copyNonNullProperties(request, user);

            // 2. Handle Address separately (because it's nested)
            if (request.getAddress() != null) {
                if (user.getAddress() == null) user.setAddress(new AddressEntity());
                BeanCopyUtils.copyNonNullProperties(request.getAddress(), user.getAddress());
            }

            // 3. Save
            return userMapper.toResponse(userRepository.save(user));
        });
    }
}
