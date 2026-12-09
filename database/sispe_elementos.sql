CREATE DATABASE IF NOT EXISTS sispe_jdbc
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE sispe_jdbc ;

DROP TABLE IF EXISTS elementos;

CREATE TABLE elementos (
    id_elemento INT AUTO_INCREMENT PRIMARY KEY,
    codigo_inventario VARCHAR(30) NOT NULL UNIQUE,
    nombre_elemento VARCHAR(100) NOT NULL,
    categoria VARCHAR(50) NOT NULL,
    sede_crea VARCHAR(80) NOT NULL,
    estado ENUM('Disponible', 'Prestado', 'Mantenimiento', 'Baja') NOT NULL DEFAULT 'Disponible',
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_estado_valido CHECK (estado IN ('Disponible', 'Prestado', 'Mantenimiento', 'Baja'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

INSERT INTO elementos (codigo_inventario, nombre_elemento, categoria, sede_crea, estado) VALUES
('CREA-CAS-001', 'Cámara Sony Alpha A6400', 'Audiovisual', 'Crea Castilla', 'Disponible'),
('CREA-CAS-002', 'Micrófono Rode Wireless GO II', 'Sonido', 'Crea Castilla', 'Prestado'),
('CREA-VDO-001', 'Consola Behringer Xenyx Q802USB', 'Sonido', 'Crea Villas del Dorado', 'Disponible'),
('CREA-VDO-002', 'Lente Sigma 16mm f/1.4 DC DN', 'Audiovisual', 'Crea Villas del Dorado', 'Mantenimiento'),
('CREA-PEP-001', 'Teclado MIDI Nektar Impact GX61', 'Música', 'Crea La Pepita', 'Disponible'),
('CREA-PEP-002', 'Guitarra Electroacústica Yamaha FX370C', 'Música', 'Crea La Pepita', 'Baja');

SELECT * FROM elementos;
