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
public class PublicationRequestDto {
    private String title;
    private String content;
    private LocalDateTime publishedAt;
    private Long authorId;
}
