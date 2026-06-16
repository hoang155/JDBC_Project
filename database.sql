CREATE DATABASE phone_shop_database;

-- ==========================================
-- 1. Tạo bảng Admin (Quản trị viên)
-- ==========================================
CREATE TABLE admin (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- ==========================================
-- 2. Tạo bảng Product (Sản phẩm)
-- ==========================================
CREATE TABLE product (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    brand VARCHAR(50) NOT NULL,
    price DECIMAL(12,2) NOT NULL,
    stock INT NOT NULL
);

-- ==========================================
-- 3. Tạo bảng customer (Khách hàng)
-- ==========================================
CREATE TABLE customer (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20),                -- NULLABLE theo mặc định trong SQL
    email VARCHAR(100) UNIQUE,        -- NULLABLE và UNIQUE
    address VARCHAR(255)
);

-- ==========================================
-- 4. Tạo bảng invoice (Hóa đơn)
-- ==========================================
CREATE TABLE invoice (
    id SERIAL PRIMARY KEY,
    customer_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, -- PostgreSQL dùng TIMESTAMP cho DATETIME
    total_amount DECIMAL(12,2) NOT NULL,
    
    -- Ràng buộc khóa ngoại trỏ tới bảng customer
    CONSTRAINT fk_invoice_customer FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE SET NULL
);

-- ==========================================
-- 5. Tạo bảng invoice_details (Chi tiết hóa đơn)
-- ==========================================
CREATE TABLE invoice_details (
    id SERIAL PRIMARY KEY,
    invoice_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    
    -- Ràng buộc khóa ngoại
    CONSTRAINT fk_details_invoice FOREIGN KEY (invoice_id) REFERENCES invoice(id) ON DELETE CASCADE,
    CONSTRAINT fk_details_product FOREIGN KEY (product_id) REFERENCES product(id)
);

-- ==========================================
-- 1. Thêm dữ liệu vào bảng Admin
-- ==========================================
INSERT INTO admin (username, password) VALUES
('superadmin', 'admin123'),
('manager_01', 'password2026'),
('accountant', 'password@123');

-- ==========================================
-- 2. Thêm dữ liệu vào bảng Product (Sản phẩm)
-- ==========================================
INSERT INTO product (name, brand, price, stock) VALUES
('iPhone 15 Pro Max 256GB', 'Apple', 29990000.00, 50),
('Galaxy S24 Ultra 512GB', 'Samsung', 26990000.00, 35),
('MacBook Air M3 13 inch', 'Apple', 27490000.00, 20),
('Tai nghe WH-1000XM5', 'Sony', 6490000.00, 100),
('Bàn phím cơ MX Mechanical', 'Logitech', 3890000.00, 15);

-- ==========================================
-- 3. Thêm dữ liệu vào bảng customer (Khách hàng)
-- ==========================================
-- Lưu ý: Cột id là SERIAL nên tự động tăng, không cần chèn thủ công.
INSERT INTO customer (name, phone, email, address) VALUES
('Nguyễn Văn A', '0901234567', 'nguyenvana@gmail.com', '123 Đường Lê Lợi, Quận 1, TP.HCM'),
('Trần Thị B', '0918888888', 'tranthib@yahoo.com', '456 Phố Huế, Quận Hai Bà Trưng, Hà Nội'),
('Lê Hoàng C', '0987654321', NULL, '789 Nguyễn Văn Linh, Quận Hải Châu, Đà Nẵng'), -- Số điện thoại có, email trống
('Phạm Minh D', NULL, 'phamminhd@outlook.com', NULL); -- Email có, điện thoại và địa chỉ trống

-- ==========================================
-- 4. Thêm dữ liệu vào bảng invoice (Hóa đơn)
-- ==========================================
-- Giả sử: 
-- Hóa đơn 1 của khách hàng Nguyễn Văn A (customer_id = 1)
-- Hóa đơn 2 của khách hàng Trần Thị B (customer_id = 2)
-- Hóa đơn 3 của khách hàng Lê Hoàng C (customer_id = 3)
INSERT INTO invoice (customer_id, created_at, total_amount) VALUES
(1, '2026-06-10 09:30:00', 36480000.00), 
(2, '2026-06-12 14:15:00', 26990000.00),
(3, CURRENT_TIMESTAMP, 7780000.00); -- Lấy thời gian hiện tại của hệ thống

-- ==========================================
-- 5. Thêm dữ liệu vào bảng invoice_details (Chi tiết hóa đơn)
-- ==========================================
-- Hóa đơn 1 (id = 1) mua: 1 iPhone 15 (product_id = 1) và 1 Tai nghe Sony (product_id = 4)
-- Tổng tiền: 29,990,000 + 6,490,000 = 36,480,000
INSERT INTO invoice_details (invoice_id, product_id, quantity, unit_price) VALUES
(1, 1, 1, 29990000.00),
(1, 4, 1, 6490000.00);

-- Hóa đơn 2 (id = 2) mua: 1 Galaxy S24 (product_id = 2)
-- Tổng tiền: 26,990,000
INSERT INTO invoice_details (invoice_id, product_id, quantity, unit_price) VALUES
(2, 2, 1, 26990000.00);

-- Hóa đơn 3 (id = 3) mua: 2 Bàn phím Logitech (product_id = 5)
-- Tổng tiền: 3,890,000 * 2 = 7,780,000
INSERT INTO invoice_details (invoice_id, product_id, quantity, unit_price) VALUES
(3, 5, 2, 3890000.00);