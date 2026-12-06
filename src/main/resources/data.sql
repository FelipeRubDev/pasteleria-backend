-- datos iniciales (las claves de todos los usuarios es 123456)
-- INSERT IGNORE: si el dato ya existe (por id) no se vuelve a insertar
INSERT IGNORE INTO categoria (id, nombre) VALUES (1, 'Tortas Cuadradas');
INSERT IGNORE INTO categoria (id, nombre) VALUES (2, 'Tortas Circulares');
INSERT IGNORE INTO categoria (id, nombre) VALUES (3, 'Postres Individuales');
INSERT IGNORE INTO categoria (id, nombre) VALUES (4, 'Productos Sin Azúcar');
INSERT IGNORE INTO categoria (id, nombre) VALUES (5, 'Pastelería Tradicional');
INSERT IGNORE INTO categoria (id, nombre) VALUES (6, 'Productos Sin Gluten');
INSERT IGNORE INTO categoria (id, nombre) VALUES (7, 'Productos Vegana');
INSERT IGNORE INTO categoria (id, nombre) VALUES (8, 'Tortas Especiales');

INSERT IGNORE INTO usuario (id, run, email, password, nombre, apellidos, rol) VALUES
(1, '123456785', 'admin@duoc.cl', '$2b$12$4oShilaZWEJZPbjMMfRtP.4ZGJ5wU7KRd6tsSgXtNbFzeFOrMM2TK', 'Administrador', 'Sistema', 'ADMIN');
INSERT IGNORE INTO usuario (id, run, email, password, nombre, apellidos, rol) VALUES
(2, '111111111', 'vendedor@duoc.cl', '$2b$12$4oShilaZWEJZPbjMMfRtP.4ZGJ5wU7KRd6tsSgXtNbFzeFOrMM2TK', 'Vendedor', 'Tienda', 'VENDEDOR');
INSERT IGNORE INTO usuario (id, run, email, password, nombre, apellidos, rol) VALUES
(3, '222222222', 'cliente@gmail.com', '$2b$12$4oShilaZWEJZPbjMMfRtP.4ZGJ5wU7KRd6tsSgXtNbFzeFOrMM2TK', 'Cliente', 'Demo', 'CLIENTE');

INSERT IGNORE INTO producto (id, codigo, nombre, descripcion, precio, precio_oferta, stock, stock_critico, imagen, categoria_id) VALUES
(1, 'P001', 'Torta Cuadrada de Chocolate', 'Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales.', 45000, 38000, 8, 3, '/img/torta_cuadrada_choc.jpg', 1),
(2, 'P002', 'Torta Cuadrada de Frutas', 'Mezcla de frutas frescas y crema chantilly sobre un suave bizcocho de vainilla.', 50000, NULL, 6, 2, '/img/torta_cua_frutas.jpg', 1),
(3, 'P003', 'Torta Circular de Vainilla', 'Bizcocho de vainilla relleno con crema pastelera y cubierto con un glaseado dulce.', 40000, NULL, 5, 2, '/img/torta_circ_vainilla.jpg', 2),
(4, 'P004', 'Torta Circular de Manjar', 'Torta tradicional chilena con manjar y nueces.', 42000, 35000, 2, 2, '/img/torta_circ_manjar.jpg', 2),
(5, 'P005', 'Mousse de Chocolate', 'Postre individual cremoso hecho con chocolate de alta calidad.', 5000, NULL, 15, 5, '/img/mousse_choc.jpg', 3),
(6, 'P006', 'Tiramisú Clásico', 'Postre italiano con capas de café, mascarpone y cacao.', 5500, 4500, 12, 4, '/img/tiramisu.jpg', 3),
(7, 'P007', 'Torta Sin Azúcar de Naranja', 'Torta ligera endulzada naturalmente, ideal para quienes buscan opciones más saludables.', 48000, NULL, 4, 2, '/img/torta_naranja.jpg', 4),
(8, 'P008', 'Cheesecake Sin Azúcar', 'Suave y cremoso, una opción perfecta para disfrutar sin culpa.', 47000, 39950, 3, 3, '/img/torta_circ_vainilla.jpg', 4),
(9, 'P009', 'Empanada de Manzana', 'Pastelería tradicional rellena de manzanas especiadas.', 3000, NULL, 20, 5, '/img/torta_cua_frutas.jpg', 5),
(10, 'P010', 'Tarta de Santiago', 'Tradicional tarta española hecha con almendras, azúcar y huevos.', 6000, NULL, 9, 3, '/img/torta_naranja.jpg', 5),
(11, 'P011', 'Brownie Sin Gluten', 'Rico y denso, perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.', 4000, NULL, 11, 4, '/img/torta_cuadrada_choc.jpg', 6),
(12, 'P012', 'Pan Sin Gluten', 'Suave y esponjoso, ideal para sándwiches o para acompañar cualquier comida.', 3500, NULL, 3, 4, '/img/torta_veg_choc.jpg', 6),
(13, 'P013', 'Torta Vegana de Chocolate', 'Torta de chocolate húmeda, hecha sin productos de origen animal.', 50000, 40000, 2, 2, '/img/torta_veg_choc.jpg', 7),
(14, 'P014', 'Galletas Veganas de Avena', 'Crujientes y sabrosas, una excelente opción para un snack saludable.', 4500, NULL, 14, 5, '/img/torta_circ_manjar.jpg', 7),
(15, 'P015', 'Torta Especial de Cumpleaños', 'Diseñada para celebraciones, personalizable con decoraciones y mensajes únicos.', 55000, NULL, 4, 2, '/img/torta_circ_vainilla.jpg', 8),
(16, 'P016', 'Torta Especial de Boda', 'Elegante y deliciosa, diseñada para ser el centro de atención en cualquier boda.', 60000, 50000, 3, 2, '/img/torta_cua_frutas.jpg', 8);
