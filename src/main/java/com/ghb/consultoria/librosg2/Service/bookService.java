package com.ghb.consultoria.librosg2.Service;

import com.ghb.consultoria.librosg2.domain.book;
import com.ghb.consultoria.librosg2.repository.bookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class bookService {

    private final bookRepository repository;

    public  bookService(bookRepository repository) {
        this.repository = repository;
    }


    @Transactional(readOnly = true)
    public List<book> findAlllistarTodo() {
        return repository.findAll();
    }
    @Transactional(readOnly = true)
    public Optional<book> findById(Long id) {
        return repository.findById(id);
    }

    public book grabar(book request) {
        return repository.save(request);
    }
    public Optional<book> editar(book request) {
        book actualizado = repository.save(request);
        return Optional.ofNullable(actualizado);
    }

    public  void  eliminar(Long id) {
        repository.deleteById(id);
    }

}
