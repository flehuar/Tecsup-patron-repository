package com.ghb.consultoria.librosg2.controller;

import com.ghb.consultoria.librosg2.Service.bookService;
import com.ghb.consultoria.librosg2.domain.book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class bookController {
    private final bookService service;

    public bookController(bookService  service) {
        this.service = service;
    }

    // ============================
    // GET: Obtener todos los libros
    // ============================
    @GetMapping
    public ResponseEntity<List<book>> getAll() {
        List<book> books = service.findAlllistarTodo();
        return ResponseEntity.ok(books);
    }

    // ============================
    // GET: Obtener libro por ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<book> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============================
    // POST: Crear un libro
    // ============================
    @PostMapping
    public ResponseEntity<book> create(@RequestBody book bookRequest) {

        book created = service.grabar(bookRequest);

        return ResponseEntity
                .created(URI.create("/api/books/" + created.getId()))
                .body(created);
    }

    // ============================
    // PUT: Actualizar un libro
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<book> update(@PathVariable Long id, @RequestBody book bookRequest) {

        return service.editar(bookRequest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============================
    // DELETE: Eliminar un libro
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (service.findById(id) == null) {
            return ResponseEntity.notFound().build();
        }
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
