CREATE TABLE IF NOT EXISTS rol (
                                   id SERIAL PRIMARY KEY,
                                   nombre VARCHAR(100) UNIQUE NOT NULL,
                                   descripcion VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS usuario (
                                       id SERIAL PRIMARY KEY,
                                       nombre VARCHAR(100) NOT NULL,
                                       apellido VARCHAR(100) NOT NULL,
                                       email VARCHAR(150) NOT NULL UNIQUE,
                                       documento_identidad BIGINT NOT NULL UNIQUE,
                                       telefono VARCHAR(20),
                                       rol_id INT NOT NULL,
                                       salario_base VARCHAR(20) NOT NULL,
                                       password VARCHAR(255) NOT NULL,
                                       CONSTRAINT fk_usuario_rol FOREIGN KEY (rol_id) REFERENCES rol(id)
);