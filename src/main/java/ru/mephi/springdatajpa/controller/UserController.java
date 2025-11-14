package ru.mephi.springdatajpa.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.springdatajpa.dto.pagination.PageRequestDto;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.user.UserRequestDto;
import ru.mephi.springdatajpa.dto.user.UserResponseDto;
import ru.mephi.springdatajpa.service.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public UserResponseDto create(@RequestBody UserRequestDto request) {
        return userService.create(request);
    }

    @GetMapping("/{id}")
    public UserResponseDto getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping
    public PageResponseDto<UserResponseDto> getAll(@ModelAttribute PageRequestDto pageRequest) {
        return userService.getAll(pageRequest);
    }

    @PutMapping("/{id}")
    public UserResponseDto update(@PathVariable Long id, @RequestBody UserRequestDto request) {
        return userService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
