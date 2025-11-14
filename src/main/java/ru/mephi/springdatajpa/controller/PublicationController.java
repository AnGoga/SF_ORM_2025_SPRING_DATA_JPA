package ru.mephi.springdatajpa.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.springdatajpa.dto.pagination.PageRequestDto;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationFullResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationRequestDto;
import ru.mephi.springdatajpa.dto.publication.PublicationShortResponseDto;
import ru.mephi.springdatajpa.service.PublicationService;

@RestController
@RequestMapping("/api/publications")
@RequiredArgsConstructor
public class PublicationController {
    private final PublicationService publicationService;

    @PostMapping
    public PublicationFullResponseDto create(@RequestBody PublicationRequestDto request) {
        return publicationService.create(request);
    }

    @GetMapping("/{id}")
    public PublicationFullResponseDto getById(@PathVariable Long id) {
        return publicationService.getById(id);
    }

    @GetMapping("/short")
    public PageResponseDto<PublicationShortResponseDto> getAllShort(@ModelAttribute PageRequestDto pageRequest) {
        return publicationService.getAllShort(pageRequest);
    }

    @GetMapping("/full")
    public PageResponseDto<PublicationFullResponseDto> getAllFull(@ModelAttribute PageRequestDto pageRequest) {
        return publicationService.getAllFull(pageRequest);
    }

    @GetMapping("/author/{authorId}")
    public PageResponseDto<PublicationShortResponseDto> getByAuthorId(
            @PathVariable Long authorId,
            @ModelAttribute PageRequestDto pageRequest
    ) {
        return publicationService.getByAuthorId(authorId, pageRequest);
    }

    @PutMapping("/{id}")
    public PublicationFullResponseDto update(@PathVariable Long id, @RequestBody PublicationRequestDto request) {
        return publicationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        publicationService.delete(id);
    }
}
