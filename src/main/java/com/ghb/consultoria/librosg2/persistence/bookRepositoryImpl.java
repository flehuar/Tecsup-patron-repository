package com.ghb.consultoria.librosg2.persistence;

import com.ghb.consultoria.librosg2.domain.book;
import com.ghb.consultoria.librosg2.persistence.entity.bookEntity;
import com.ghb.consultoria.librosg2.persistence.jpa.bookJpaRepository;
import com.ghb.consultoria.librosg2.persistence.mapper.bookMapper;
import com.ghb.consultoria.librosg2.repository.bookRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class bookRepositoryImpl implements bookRepository {

    //DECLARACIÓN DE VARIABLES PARA INICIALIZAR LA INYECCIÓN DE DEPENDENCIAS
    private final bookJpaRepository repository;
    private final bookMapper mapper;


    public  bookRepositoryImpl(bookJpaRepository repository, bookMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }


    @Override
    @Transactional(readOnly = true)
    public Optional<book> findById(Long id) {
        return repository.findById(id).map(mapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<book> findAll() {
        List<bookEntity> entities = repository.findAll();
        return mapper.toDomainList(entities);
    }

    @Override
    public book save(book task) {
        bookEntity entity = mapper.toEntity(task);
        bookEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
