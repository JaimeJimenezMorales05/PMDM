-- Base de datos pmdm con la tabla coches.
-- En phpMyAdmin: pestaña Importar, elige este archivo y pulsa Continuar.

SET NAMES utf8mb4;
CREATE DATABASE IF NOT EXISTS pmdm CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pmdm;

DROP TABLE IF EXISTS coches;
CREATE TABLE coches (
    id INT AUTO_INCREMENT PRIMARY KEY,
    modelo VARCHAR(100) NOT NULL,
    marca VARCHAR(100) NOT NULL,
    imagen VARCHAR(255) NOT NULL
);

INSERT INTO coches (modelo, marca, imagen) VALUES
('Ibiza', 'Seat', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/84/2018_SEAT_Ibiza_SE_Technology_MPi_1.0_Front.jpg/500px-2018_SEAT_Ibiza_SE_Technology_MPi_1.0_Front.jpg'),
('Golf', 'Volkswagen', 'https://hips.hearstapps.com/hmg-prod/images/2025-volkswagen-golf-r-159-68e3cbbcc9a7e.jpg'),
('Corolla', 'Toyota', 'https://upload.wikimedia.org/wikipedia/commons/thumb/e/eb/2011_Toyota_Corolla_--_NHTSA.jpg/500px-2011_Toyota_Corolla_--_NHTSA.jpg'),
('Clio', 'Renault', 'https://upload.wikimedia.org/wikipedia/commons/thumb/c/c6/Renault_Clio_V_%282023%29_1X7A1577.jpg/500px-Renault_Clio_V_%282023%29_1X7A1577.jpg'),
('Model 3', 'Tesla', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/86/Tesla_Model_3_%282023%29_IMG_9488_%28cropped%29.jpg/500px-Tesla_Model_3_%282023%29_IMG_9488_%28cropped%29.jpg'),
('Mustang', 'Ford', 'https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/2002FordMustang.jpg/250px-2002FordMustang.jpg'),
('Serie 3', 'BMW', 'https://upload.wikimedia.org/wikipedia/commons/thumb/8/8d/BMW_G20_IMG_0167.jpg/500px-BMW_G20_IMG_0167.jpg'),
('911', 'Porsche', 'https://upload.wikimedia.org/wikipedia/commons/thumb/b/b8/Porsche_992_Carrera_S_coupe_IMG_5838.jpg/500px-Porsche_992_Carrera_S_coupe_IMG_5838.jpg');