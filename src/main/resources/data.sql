-- Limpiar datos existentes (opcional)
DELETE FROM books;

-- Resetear secuencia de IDs
ALTER TABLE books ALTER COLUMN id RESTART WITH 1;




INSERT INTO books (titulo, autor, isbn, genero, anio_publicacion)
VALUES
('Esclavo de las sombras', 'guillermo del toro', 'ISBN-XXX-X-XXXX-XXXX-X','Ciencia ficción', 2020),
('libro 001', 'autor 002', 'ISBN-YYY-Y-YYYY-YYYY-Y','Misterio', 2020);

