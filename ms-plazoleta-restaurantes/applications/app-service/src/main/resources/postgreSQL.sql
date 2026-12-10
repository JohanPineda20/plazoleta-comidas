INSERT INTO categorias (id, nombre)
VALUES (1, 'Entradas'),
       (2, 'Fuertes'),
       (3, 'Postres'),
       (4, 'Bebidas');
ALTER SEQUENCE public.categorias_id_seq RESTART 5;