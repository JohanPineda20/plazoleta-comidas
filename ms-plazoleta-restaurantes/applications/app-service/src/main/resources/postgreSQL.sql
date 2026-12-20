INSERT INTO categorias (id, nombre, descripcion)
VALUES (1, 'Entradas', 'Platos que se sirven al inicio de la comida'),
       (2, 'Fuertes', 'Platos principales que contienen una proteina'),
       (3, 'Postres', 'Dulces que se sirven al final de la comida'),
       (4, 'Bebidas', 'Liquidos que se consumen durante la comida');
ALTER SEQUENCE public.categorias_id_seq RESTART 5;

CREATE UNIQUE INDEX uk_plato_nombre_categoria_restaurante_activo
ON platos (LOWER(nombre), categoria_id, restaurante_id)
WHERE activo = TRUE;

CREATE UNIQUE INDEX uk_pedido_activo_cliente_restaurante
    ON pedidos (cliente_id, restaurante_id)
    WHERE estado IN ('PENDIENTE', 'EN_PREPARACION', 'LISTO');

ALTER TABLE pedidos
ADD CONSTRAINT pedidos_estado_empleado_check
CHECK (
    (estado IN ('PENDIENTE', 'CANCELADO') AND empleado_id IS NULL)
    OR
    (estado IN ('EN_PREPARACION', 'LISTO', 'ENTREGADO') AND empleado_id IS NOT NULL)
);