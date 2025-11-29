package com.ghb.consultoria.librosg2.repository;

import com.ghb.consultoria.librosg2.domain.book;

import java.util.List;
import java.util.Optional;

public interface bookRepository {
    Optional<book> findById(Long id);

    List<book> findAll();

    book save(book task);

    void deleteById(Long id);


}
