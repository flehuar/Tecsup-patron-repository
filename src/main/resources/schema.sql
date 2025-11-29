-- ========================================
-- SCRIPT DE CREACIÓN DE TABLAS
-- Base de datos: H2
-- ========================================

DROP TABLE IF EXISTS books;

--CREAR TABLA
CREATE TABLE books
(

    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo          VARCHAR(300),
    autor           VARCHAR(200),
    isbn            VARCHAR(100) NOT NULL,
    genero          VARCHAR(50)  NOT NULL,
    anio_publicacion INT
);

CREATE INDEX idx_books_titulo ON books (titulo);


-- Comentarios de documentación
COMMENT
ON TABLE books IS 'Tabla para almacenar libros';
COMMENT
ON COLUMN books.id IS 'Identificador único del libro';