package ru.mephi.springdatajpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.springdatajpa.database.entity.User;
import ru.mephi.springdatajpa.dto.pagination.PageRequestDto;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.user.UserRequestDto;
import ru.mephi.springdatajpa.dto.user.UserResponseDto;
import ru.mephi.springdatajpa.mapper.UserMapper;
import ru.mephi.springdatajpa.database.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional
    public UserResponseDto create(UserRequestDto request) {
        User user = userMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponseDto getById(Long id) {
        User user = findEntityById(id);
        return userMapper.toDto(user);
    }

    @Transactional(readOnly = true)
    public PageResponseDto<UserResponseDto> getAll(PageRequestDto pageRequest) {
        Page<User> userPage = userRepository.findAll(pageRequest.toPageable());
        return userMapper.toPageResponse(userPage);
    }

    @Transactional
    public UserResponseDto update(Long id, UserRequestDto request) {
        User user = findEntityById(id);
        userMapper.update(request, user);
        User updatedUser = userRepository.save(user);
        return userMapper.toDto(updatedUser);
    }

    @Transactional
    public void delete(Long id) {
        findEntityById(id);
        userRepository.deleteById(id);
    }

    public User findEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
}
