package ru.mephi.springdatajpa.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.springdatajpa.database.entity.Publication;
import ru.mephi.springdatajpa.database.entity.User;
import ru.mephi.springdatajpa.dto.pagination.PageRequestDto;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationFullResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationRequestDto;
import ru.mephi.springdatajpa.dto.publication.PublicationShortResponseDto;
import ru.mephi.springdatajpa.mapper.PublicationMapper;
import ru.mephi.springdatajpa.database.repository.PublicationRepository;

@Service
@RequiredArgsConstructor
public class PublicationService {
    private final PublicationRepository publicationRepository;
    private final UserService userService;
    private final PublicationMapper publicationMapper;

    @Transactional
    public PublicationFullResponseDto create(PublicationRequestDto request) {
        User author = userService.findEntityById(request.getAuthorId());
        Publication publication = publicationMapper.toEntity(request);
        publication.setAuthor(author);
        Publication savedPublication = publicationRepository.save(publication);
        return publicationMapper.toFullDto(savedPublication);
    }

    @Transactional(readOnly = true)
    public PublicationFullResponseDto getById(Long id) {

        Sort sort = Sort.by("id", "num1");
        publicationRepository.findAll(sort);

        Publication publication = findEntityById(id);
        return publicationMapper.toFullDto(publication);
    }

    @Transactional(readOnly = true)
    public PageResponseDto<PublicationShortResponseDto> getAllShort(PageRequestDto pageRequest) {
        Page<Publication> publicationPage = publicationRepository.findAll(pageRequest.toPageable());
        return publicationMapper.toPageResponseShort(publicationPage);
    }

    @Transactional(readOnly = true)
    public PageResponseDto<PublicationFullResponseDto> getAllFull(PageRequestDto pageRequest) {
        Page<Publication> publicationPage = publicationRepository.findAll(pageRequest.toPageable());
        return publicationMapper.toPageResponseFull(publicationPage);
    }

    @Transactional(readOnly = true)
    public PageResponseDto<PublicationShortResponseDto> getByAuthorId(Long authorId, PageRequestDto pageRequest) {
        Page<Publication> publicationPage = publicationRepository.findByAuthorId(authorId, pageRequest.toPageable());
        return publicationMapper.toPageResponseShort(publicationPage);
    }

    @Transactional
    public PublicationFullResponseDto update(Long id, PublicationRequestDto request) {
        Publication publication = findEntityById(id);

        if (request.getAuthorId() != null && !request.getAuthorId().equals(publication.getAuthor().getId())) {
            User newAuthor = userService.findEntityById(request.getAuthorId());
            publication.setAuthor(newAuthor);
        }

        publicationMapper.update(request, publication);
        Publication updatedPublication = publicationRepository.save(publication);
        return publicationMapper.toFullDto(updatedPublication);
    }

    @Transactional
    public void delete(Long id) {
        findEntityById(id);
        publicationRepository.deleteById(id);
    }

    private Publication findEntityById(Long id) {
        return publicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Publication not found with id: " + id));
    }
}
