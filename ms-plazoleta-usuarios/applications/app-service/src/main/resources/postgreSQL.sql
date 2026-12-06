INSERT INTO rol (id, nombre) VALUES (1, 'Administrador');
INSERT INTO rol (id, nombre) VALUES (2, 'Propietario');

INSERT INTO usuario (nombre, apellido, documento_identidad, celular, fecha_nacimiento, correo, clave, rol_id)
VALUES ('John', 'Doe', '123456789','1234567890', '1990-01-01','john.doe@example.com', 'hashed_password', 1);
