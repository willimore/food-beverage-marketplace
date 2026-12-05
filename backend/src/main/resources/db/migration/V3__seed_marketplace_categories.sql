
-- ============================================
-- V3: Seed Marketplace Categories
-- ============================================

-- Food categories
INSERT INTO categories (name, description, product_type)
VALUES
    ('Main Courses', 'Main meal dishes and entrees', 'FOOD'),
    ('Appetizers', 'Starters and small dishes served before meals', 'FOOD'),
    ('Desserts', 'Sweet dishes and desserts', 'FOOD'),
    ('Seafood', 'Fish and seafood-based dishes', 'FOOD');

-- Beverage categories
INSERT INTO categories (name, description, product_type)
VALUES
    ('Cocktails', 'Alcoholic mixed drinks and cocktails', 'BEVERAGE'),
    ('Mocktails', 'Non-alcoholic mixed drinks', 'BEVERAGE'),
    ('Non-Alcoholic Drinks', 'Other non-alcoholic beverages', 'BEVERAGE');
