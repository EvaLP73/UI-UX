drop database if exists excursiones;
create database excursiones;

use excursiones;
CREATE TABLE cliente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    apellidos VARCHAR(100),
    mail VARCHAR(100) UNIQUE,
    telefono VARCHAR(15),
    contraseña VARCHAR(10)
);
ALTER TABLE cliente CHANGE `contraseña` contrasena VARCHAR(10);

INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES
('Ana', 'Pérez', 'ana.perez@email.com', '612345678', 'ap123');

INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES
('Luis', 'Gómez', 'luis.gomez@example.net', '698765432', 'lg456');

INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES
('Sofía', 'Martínez', 'sofia.m@domain.org', '654321987', 'sm789');

INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES
('Javier', 'López', 'javi.l@provider.es', '633221144', 'jl012');

INSERT INTO cliente (nombre, apellidos, mail, telefono, contrasena) VALUES
('Elena', 'Ruiz', 'elena.r@server.com', '677889900', 'er345');


CREATE TABLE excursion (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    descripcion TEXT,
    precio DECIMAL(10, 2),
    provincia VARCHAR(50)
);

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de Riazor (A Coruña)', 'Emblemática playa urbana con paseo marítimo.', 25.50, 'La Coruña');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Fervenza do Ézaro (Dumbría)', 'Impresionante cascada desembocando al mar.', 30.00, 'La Coruña');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de Carnota', 'Extensa playa virgen con dunas y marismas.', 20.75, 'La Coruña');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de las Catedrales (Ribadeo)', 'Espectacular playa con formaciones rocosas.', 35.20, 'Lugo');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Fervenza de Augacaída (Pantón)', 'Hermosa cascada en un entorno natural tranquilo.', 28.90, 'Lugo');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de Xilloi (O Vicedo)', 'Playa pintoresca con arena fina y aguas claras.', 22.15, 'Lugo');
INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Termas de Outariz (Ourense)', 'Relajantes termas al aire libre junto al río.', 40.00, 'Orense');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Fervenza do Toxa (Silleda)', 'Una de las cascadas más altas de Galicia.', 32.50, 'Orense');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Pozo dos Mouros (Montederramo)', 'Zona con pozas y pequeñas cascadas en la montaña.', 27.00, 'Orense');
INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de Rodas (Islas Cíes)', 'Considerada una de las playas más bonitas del mundo.', 45.99, 'Pontevedra');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Fervenza do Barosa (Barro)', 'Bonita cascada con molinos de agua restaurados.', 29.50, 'Pontevedra');

INSERT INTO excursion (nombre, descripcion, precio, provincia) VALUES
('Playa de A Lanzada (O Grove)', 'Extensa playa ideal para deportes acuáticos.', 24.30, 'Pontevedra');

 CREATE TABLE reservas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    clienteId INT,
    excursionId INT,
    cantidadPersonas INT,
    fechaReserva TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total DECIMAL(10, 2),
    FOREIGN KEY (clienteId) REFERENCES cliente(id),
    FOREIGN KEY (excursionId) REFERENCES excursion(id)
); 



INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(1, 1, 2);  -- Ana reserva Playa de Riazor para 2 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(1, 4, 3);  -- Ana reserva Playa de las Catedrales para 3 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas, total) VALUES
(2, 2, 1, 45.5);  -- Luis reserva Fervenza do Ézaro para 1 persona
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(3, 10, 4); -- Sofía reserva Playa de Rodas para 4 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(3, 11, 2);  -- Sofía reserva Fervenza do Barosa para 2 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(4, 7, 1);  -- Javier reserva Termas de Outariz para 1 persona
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(5, 3, 2);  -- Elena reserva Playa de Carnota para 2 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(5, 6, 5);  -- Elena reserva Playa de Xilloi para 5 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas, total) VALUES
(2, 8, 3, 30);  -- Luis reserva Fervenza do Toxa para 3 personas
INSERT INTO reservas (clienteId, excursionId, cantidadPersonas) VALUES
(4, 9, 2);  -- Javier reserva Pozo dos Mouros para 2 personas

CREATE TABLE opiniones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    clienteId INT,
    excursionId INT,
    texto TEXT,
    valoracion INT CHECK (valoracion BETWEEN 1 AND 5),
    fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (clienteId) REFERENCES cliente(id),
    FOREIGN KEY (excursionId) REFERENCES excursion(id)
);
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(1, 1, 'Una playa preciosa, ideal para familias.', 5); -- Ana opina sobre Playa de Riazor
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(1, 4, 'Impresionante la fuerza del mar en las Catedrales.', 5); -- Ana opina sobre Playa de las Catedrales
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(2, 2, 'La cascada es espectacular, merece la visita.', 4); -- Luis opina sobre Fervenza do Ézaro
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(3, 10, 'Las Islas Cíes son un paraíso, la playa de Rodas es increíble.', 5); -- Sofía opina sobre Playa de Rodas
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(3, 11, 'Un lugar tranquilo y bonito para ver una cascada.', 4); -- Sofía opina sobre Fervenza do Barosa
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(4, 7, 'Las termas son muy relajantes, un buen plan.', 4); -- Javier opina sobre Termas de Outariz
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(5, 3, 'Una playa muy extensa, ideal para pasear.', 3); -- Elena opina sobre Playa de Carnota
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(5, 6, 'La playa es bonita pero había mucha gente.', 3); -- Elena opina sobre Playa de Xilloi
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(2, 8, 'La fervenza es alta e imponente.', 5); -- Luis opina sobre Fervenza do Toxa
INSERT INTO opiniones (clienteId, excursionId, texto, valoracion) VALUES
(4, 9, 'Un rincón natural curioso con las formaciones rocosas.', 4); -- Javier opina sobre Pozo dos Mouros

-- todos los datos y reservas de un cliente concreto
SELECT c.nombre, c.apellidos, r.excursionId, r.fechaReserva, r.cantidadPersonas, r.total
FROM reservas r
JOIN cliente c ON r.clienteId = c.id
WHERE c.id = 2;
SELECT 
    c.nombre AS cliente_nombre,
    c.apellidos AS cliente_apellidos,
    r.id AS reserva_id,
    e.id AS excursion_id,
    e.nombre AS excursion_nombre,
    e.provincia AS excursion_provincia,
    e.precio AS excursion_precio,
    r.fechaReserva AS reserva_fecha,
    r.cantidadPersonas AS cantidad_personas,
    r.total AS total_reserva   
FROM 
    cliente c
LEFT JOIN 
    reservas r ON c.id = r.clienteId
LEFT JOIN 
    excursion e ON r.excursionId = e.id
WHERE 
    c.id = 2;
    DESCRIBE cliente;
SELECT * FROM cliente WHERE nombre = 'Eva'   AND contrasena = 'profesor';
-- todos los datos de todas las excursiones
SELECT * FROM reservas where clienteId= 2;
SELECT * FROM opiniones;
SELECT 
    c.nombre,
    c.apellidos,
    o.clienteId,
    o.excursionId,
    o.texto,
    o.valoracion,
    o.fecha
FROM 
    opiniones o
JOIN 
    cliente c ON o.clienteId = c.id;
    SELECT 
    c.nombre AS nombre_cliente,
    c.apellidos,
    e.nombre AS nombre_excursion,
    o.clienteId,
    o.excursionId,
    o.texto,
    o.valoracion,
    o.fecha
FROM 
    opiniones o
JOIN 
    cliente c ON o.clienteId = c.id
JOIN 
    excursion e ON o.excursionId = e.id;
select * from opiniones;