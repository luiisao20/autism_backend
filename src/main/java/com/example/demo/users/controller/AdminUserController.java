package com.example.demo.users.controller;

import com.example.demo.users.dto.CreateUserRequest;
import com.example.demo.users.dto.UpdateUserRequest;
import com.example.demo.users.dto.UpdateUserStatusRequest;
import com.example.demo.users.dto.UserResponse;
import com.example.demo.users.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<UserResponse> list() {
        return userService.listUsers();
    }

    @GetMapping("/{uuid}")
    public UserResponse get(@PathVariable UUID uuid) {
        return userService.getUser(uuid);
    }

    @PutMapping("/{uuid}")
    public UserResponse update(@PathVariable UUID uuid, @Valid @RequestBody UpdateUserRequest request) {
        return userService.updateUser(uuid, request);
    }

    @PatchMapping("/{uuid}/status")
    public UserResponse updateStatus(
            @PathVariable UUID uuid,
            @Valid @RequestBody UpdateUserStatusRequest request
    ) {
        return userService.updateStatus(uuid, request.status());
    }
}
