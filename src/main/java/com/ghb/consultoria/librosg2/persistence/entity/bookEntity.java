package com.ghb.consultoria.librosg2.persistence.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.Comment;

@Entity
@Table(name = "books")
@Check(constraints = "anioPublicacion BETWEEN 1000 AND 2025")
@Comment("Tabla para almacenar libros")

public class bookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("Identificador único del libro")
    private Long id;

    @Column(length = 300)
    private String titulo;

    @Column(length = 200)
    private String autor;

    @Column(nullable = false, length = 100)
    private String isbn;

    @Column(nullable = false, length = 50)
    private String genero;

    private Integer anioPublicacion;

    // ====== Constructors ======
    public bookEntity() {}

    public bookEntity(String titulo, String autor, String isbn, String genero, Integer anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.genero = genero;
        this.anioPublicacion = anioPublicacion;
    }

    // ====== Getters & Setters ======
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }
}