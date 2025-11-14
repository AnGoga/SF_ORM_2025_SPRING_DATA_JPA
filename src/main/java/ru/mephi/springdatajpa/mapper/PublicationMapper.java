package ru.mephi.springdatajpa.mapper;

import org.mapstruct.*;
import org.springframework.data.domain.Page;
import ru.mephi.springdatajpa.database.entity.Publication;
import ru.mephi.springdatajpa.dto.pagination.PageResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationFullResponseDto;
import ru.mephi.springdatajpa.dto.publication.PublicationRequestDto;
import ru.mephi.springdatajpa.dto.publication.PublicationShortResponseDto;

@Mapper(componentModel = "spring", uses = {UserMapper.class}, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface PublicationMapper {

    @Mapping(target = "author", ignore = true)
    @Mapping(target = "id", ignore = true)
    Publication toEntity(PublicationRequestDto dto);

    PublicationFullResponseDto toFullDto(Publication entity);

    @Mapping(target = "authorName", expression = "java(entity.getAuthor().getName() + \" \" + entity.getAuthor().getLastName())")
    PublicationShortResponseDto toShortDto(Publication entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "id", ignore = true)
    void update(PublicationRequestDto dto, @MappingTarget Publication entity);

    default PageResponseDto<PublicationShortResponseDto> toPageResponseShort(Page<Publication> page) {
        Page<PublicationShortResponseDto> dtoPage = page.map(this::toShortDto);
        return PageResponseDto.of(dtoPage);
    }

    default PageResponseDto<PublicationFullResponseDto> toPageResponseFull(Page<Publication> page) {
        Page<PublicationFullResponseDto> dtoPage = page.map(this::toFullDto);
        return PageResponseDto.of(dtoPage);
    }
}
