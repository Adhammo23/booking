package com.adham.booking.user;

import com.adham.booking.common.ApiResponse.ApiResponse;
import com.adham.booking.user.dto.UserRequest;
import com.adham.booking.user.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> save(@Valid @RequestBody UserRequest userRequest){

        UserResponse userResponse = userService.save(userRequest);

        ApiResponse<UserResponse> response = ApiResponse.success(userResponse,"user created");

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
