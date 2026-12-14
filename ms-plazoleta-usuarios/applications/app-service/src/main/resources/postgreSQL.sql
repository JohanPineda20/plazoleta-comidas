INSERT INTO roles (id, nombre)
VALUES (1, 'Administrador'),
       (2, 'Propietario'),
       (3, 'Empleado'),
       (4, 'Cliente');
ALTER SEQUENCE public.roles_id_seq RESTART 3;

INSERT INTO usuarios (nombre, apellido, documento_identidad, celular, fecha_nacimiento, correo, clave, rol_id)
VALUES ('John', 'Doe', '123456789','1234567890', '1990-01-01','john.doe@example.com', '$2a$10$Nme8VPYNHjps/lZ95zwV2eHhXv0raQ4OF7wT88LauSi.8l/pexnpu', 1);
