INSERT INTO roles (id, nombre)
VALUES (1, 'Administrador'),
       (2, 'Propietario');
ALTER SEQUENCE public.roles_id_seq RESTART 3;

INSERT INTO usuarios (nombre, apellido, documento_identidad, celular, fecha_nacimiento, correo, clave, rol_id)
VALUES ('John', 'Doe', '123456789','1234567890', '1990-01-01','john.doe@example.com', 'hashed_password', 1);
