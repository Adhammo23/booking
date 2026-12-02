package com.adham.booking.user;

import com.adham.booking.user.dto.UserRequest;
import com.adham.booking.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final Role LEARNER = Role.LEARNER;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse save(UserRequest user) {
        if (userRepository.existsByEmail(user.email())) {
            throw new IllegalArgumentException("Email already exists");
        }
        User newUser = new User();
        newUser.setEmail(user.email());
        newUser.setPassword(user.password());
        newUser.setPassword(passwordEncoder.encode(user.password()));
        newUser.setFullName(user.fullName());
        newUser.setRole(LEARNER);

        userRepository.save(newUser);
        return UserResponse.toResponse(newUser);
    }
}
