package ru.mephi.springdatajpa.mapper;

import org.mapstruct.*;
import org.springframework.data.domain.Page;
import ru.mephi.springdatajpa.database.entity.User;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.user.UserRequestDto;
import ru.mephi.springdatajpa.dto.user.UserResponseDto;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    User toEntity(UserRequestDto dto);

    UserResponseDto toDto(User entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void update(UserRequestDto dto, @MappingTarget User entity);

    default PageResponseDto<UserResponseDto> toPageResponse(Page<User> page) {
        Page<UserResponseDto> dtoPage = page.map(this::toDto);
        return PageResponseDto.of(dtoPage);
    }
}
