package ru.mephi.springdatajpa.dto.publication;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.mephi.springdatajpa.dto.user.UserResponseDto;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PublicationFullResponseDto {
    private Long id;
    private String title;
    private String content;
    private LocalDateTime publishedAt;
    private UserResponseDto author;
}
