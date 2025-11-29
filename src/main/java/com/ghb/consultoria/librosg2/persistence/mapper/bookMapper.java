package com.ghb.consultoria.librosg2.persistence.mapper;

import com.ghb.consultoria.librosg2.domain.book;
import com.ghb.consultoria.librosg2.persistence.entity.bookEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class bookMapper {
    // ====== Entity → Domain ======

    public book toDomain(bookEntity entity) {
        if (entity == null) {
            return null;
        }

        book domain = new book();
        domain.setId(entity.getId());
        domain.setTitulo(entity.getTitulo());
        domain.setAutor(entity.getAutor());
        domain.setIsbn(entity.getIsbn());
        domain.setGenero(entity.getGenero());
        domain.setAnioPublicacion(entity.getAnioPublicacion());

        return domain;
    }

    // ====== Domain → Entity ======

    public bookEntity toEntity(book domain) {
        if (domain == null) {
            return null;
        }

        bookEntity entity = new bookEntity();
        entity.setId(domain.getId()); // se respeta en caso de update
        entity.setTitulo(domain.getTitulo());
        entity.setAutor(domain.getAutor());
        entity.setIsbn(domain.getIsbn());
        entity.setGenero(domain.getGenero());
        entity.setAnioPublicacion(domain.getAnioPublicacion());

        return entity;
    }


    // ====== Lista Entity → Lista Domain ======

    public List<book> toDomainList(List<bookEntity> entities) {
        return entities.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    // ====== Lista Domain → Lista Entity ======

    public List<bookEntity> toEntityList(List<book> domains) {
        return domains.stream()
                .map(this::toEntity)
                .collect(Collectors.toList());
    }
}

