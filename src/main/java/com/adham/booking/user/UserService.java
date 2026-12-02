package com.adham.booking.user;

import com.adham.booking.common.exception.BusinessException;
import com.adham.booking.common.exception.ErrorCode;
import com.adham.booking.user.dto.UserRequest;
import com.adham.booking.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponse save(UserRequest user) {
        String email = user.email().toLowerCase().trim();
        if (userRepository.existsByEmail(email)){
            throw new BusinessException("Email already exists",
                    ErrorCode.USER_ALREADY_EXISTS,
                    HttpStatus.CONFLICT);
        }
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(user.password()));
        newUser.setFullName(user.fullName());
        newUser.setRole(Role.LEARNER);

        userRepository.save(newUser);
        return UserResponse.toResponse(newUser);
    }
}
