package ru.mephi.springdatajpa.dto.publication;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PublicationShortResponseDto {
    private Long id;
    private String title;
    private LocalDateTime publishedAt;
    private String authorName;
}
