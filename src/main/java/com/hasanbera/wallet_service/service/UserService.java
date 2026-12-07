package com.hasanbera.wallet_service.service;

import com.hasanbera.wallet_service.dto.CreateUserRequest;
import com.hasanbera.wallet_service.dto.UserResponse;
import com.hasanbera.wallet_service.entity.User;
import com.hasanbera.wallet_service.exception.DuplicateResourceException;
import com.hasanbera.wallet_service.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Bu email adresi zaten kayıtlı!");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());

        User saved = userRepository.save(user);
        return UserResponse.from(saved);
    }
}
