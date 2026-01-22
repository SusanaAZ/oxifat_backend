INSERT IGNORE INTO productos (id, nombre, descripcion, precio, tipo, activo) VALUES
(1, 'Reductor', 'Producto reductor básico', 1250.00, 'REDUCTOR', true),
(2, 'Reductor Especial', 'Reductor versión especial', 2000.00, 'REDUCTOR', true),
(3, 'Reductor Super', 'Reductor versión super', 2500.00, 'REDUCTOR', true),
(4, 'BioForte', 'Producto BioForte básico', 1250.00, 'BIOFORTE', true),
(5, 'BioForte Especial', 'BioForte versión especial', 2000.00, 'BIOFORTE', true),
(6, 'BioForte Super', 'BioForte versión super', 2500.00, 'BIOFORTE', true),
(7, 'Combo', 'Combo básico', 1250.00, 'COMBO', true),
(8, 'Combo Especial', 'Combo especial', 2000.00, 'COMBO', true),
(9, 'Combo Super', 'Combo super', 2500.00, 'COMBO', true);

-- Admin demo
INSERT IGNORE INTO usuarios (id, nombre, email, password, rol, altura_cm, peso_kg, padecimientos)
VALUES (1, 'Admin', 'admin@oxifat.com', '1234567', 'ADMIN', NULL, NULL, NULL);

-- Contenido mínimo (opcional)
INSERT IGNORE INTO contenido_secciones (clave, titulo, contenido)
VALUES ('PREGUNTAS_FRECUENTES', 'Preguntas Frecuentes', 'Aquí va el contenido de FAQ...');
