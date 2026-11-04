-- =========================================================================
-- SCRIPT DE INICIALIZACIÓN DE PRODUCTOS - AMWAY (Catálogo Oficial)
-- =========================================================================

-- Limpiar tabla previamente si se usa create-drop o para evitar duplicados
-- DELETE FROM producto;

-- 1. Línea Nutrición (Nutrilite)
INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('121576', 'Multivitaminas / Multiminerales / Fitonutrientes Nutrilite™ Double X™', 'NUTRITION', 29.79, 65.81, 86.87, 72.39, 10.00, 'RS-ES-NUT-001');[cite: 5]

INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('120571', 'Nutrilite™ Balance Within™ Probiotics', 'NUTRITION', 17.05, 37.66, 49.72, 41.43, 10.00, 'RS-ES-NUT-002');[cite: 6]

INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('110606', 'Cal mag D Plus Nutrilite™', 'NUTRITION', 10.19, 22.51, 29.71, 24.76, 10.00, 'RS-ES-NUT-003');[cite: 7]

-- 2. Línea Control de Peso / Estilo de Vida Activo
INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('121056', 'Barrita Sustitutiva de la Comida bodykey by Nutrilite™ - Sabor Chocolate Negro', 'NUTRITION', 21.27, 47.00, 62.04, 51.70, 10.00, 'RS-ES-NUT-004');[cite: 8]

-- 3. Línea Cuidado Personal (Glister)
INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('124106', 'Pasta Dentífrica Multiacción glister™', 'PERSONAL_CARE', 2.85, 6.29, 9.13, 7.61, 21.00, NULL);[cite: 16]

-- 4. Línea Hogar (Amway Home / L.O.C.)
INSERT INTO producto (sku_amway, nombre, linea, pv, bv, precio_pvp, precio_coste_abo, porcentaje_iva, registro_sanitario)
VALUES ('0001', 'Limpiador Multiusos L.O.C.™', 'HOME', 4.11, 9.07, 13.16, 10.97, 21.00, NULL);[cite: 20]