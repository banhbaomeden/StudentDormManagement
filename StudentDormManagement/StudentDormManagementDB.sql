IF DB_ID('StudentDormManagementDB') IS NULL
    CREATE DATABASE StudentDormManagementDB;
GO

USE StudentDormManagementDB;
GO

CREATE TABLE Users (
    user_id INT IDENTITY(1,1) PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name NVARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20),
    avatar VARCHAR(255),
    role VARCHAR(20) CHECK(role IN ('OWNER','STUDENT')),
    status BIT DEFAULT 1,
    created_at DATETIME DEFAULT GETDATE()
);

CREATE TABLE Students (
    student_id INT IDENTITY(1,1) PRIMARY KEY,
    user_id INT,
    full_name NVARCHAR(100),
    gender NVARCHAR(10),
    dob DATE,
    cccd VARCHAR(20),
    school NVARCHAR(100),
    phone VARCHAR(20),
    email VARCHAR(100),
    address NVARCHAR(255),
    avatar VARCHAR(255),
    FOREIGN KEY(user_id) REFERENCES Users(user_id)
);

CREATE TABLE Rooms(
    room_id INT IDENTITY(1,1) PRIMARY KEY,
    room_code VARCHAR(20),
    area FLOAT,
    capacity INT,
    price DECIMAL(12,2),
    status VARCHAR(20) CHECK(status IN ('EMPTY','RENTED','MAINTENANCE')),
    image_path VARCHAR(255)
);

CREATE TABLE Contracts(
    contract_id INT IDENTITY(1,1) PRIMARY KEY,
    student_id INT,
    room_id INT,
    start_date DATE,
    end_date DATE,
    deposit DECIMAL(12,2),
    status VARCHAR(20) CHECK(status IN ('ACTIVE','EXPIRED','CANCELLED')),
    FOREIGN KEY(student_id) REFERENCES Students(student_id),
    FOREIGN KEY(room_id) REFERENCES Rooms(room_id)
);

CREATE TABLE Utilities(
    utility_id INT IDENTITY(1,1) PRIMARY KEY,
    room_id INT,
    month INT,
    year INT,
    electric_old INT,
    electric_new INT,
    water_old INT,
    water_new INT,
    electric_price DECIMAL(10,2),
    water_price DECIMAL(10,2),
    FOREIGN KEY(room_id) REFERENCES Rooms(room_id)
);

CREATE TABLE Bills(
    bill_id INT IDENTITY(1,1) PRIMARY KEY,
    room_id INT,
    month INT,
    year INT,
    room_fee DECIMAL(12,2),
    electric_fee DECIMAL(12,2),
    water_fee DECIMAL(12,2),
    internet_fee DECIMAL(12,2),
    service_fee DECIMAL(12,2),
    total DECIMAL(12,2),
    status VARCHAR(20) CHECK(status IN ('UNPAID','PAID','OVERDUE')),
    FOREIGN KEY(room_id) REFERENCES Rooms(room_id)
);

CREATE TABLE Assets(
    asset_id INT IDENTITY(1,1) PRIMARY KEY,
    room_id INT,
    name NVARCHAR(100),
    quantity INT,
    status NVARCHAR(50),
    purchase_date DATE,
    FOREIGN KEY(room_id) REFERENCES Rooms(room_id)
);

CREATE TABLE Notifications(
    notification_id INT IDENTITY(1,1) PRIMARY KEY,
    title NVARCHAR(200),
    content NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE()
);

CREATE TABLE MaintenanceRequests(
    request_id INT IDENTITY(1,1) PRIMARY KEY,
    student_id INT,
    room_id INT,
    description NVARCHAR(MAX),
    status VARCHAR(20) CHECK(status IN ('PENDING','PROCESSING','DONE')),
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY(student_id) REFERENCES Students(student_id),
    FOREIGN KEY(room_id) REFERENCES Rooms(room_id)
);

INSERT INTO Users(username, password, full_name, email, phone, role, status)
VALUES
('owner', '123456', N'Chu tro', 'owner@example.com', '0900000000', 'OWNER', 1),
('student1', '123456', N'Nguyen Van A', 'student1@example.com', '0911111111', 'STUDENT', 1),
('student2', '123456', N'Tran Thi B', 'student2@example.com', '0922222222', 'STUDENT', 1);

INSERT INTO Students(user_id, full_name, gender, dob, cccd, school, phone, email, address)
VALUES
(2, N'Nguyen Van A', N'Nam', '2004-01-10', '001204000001', N'FPT University', '0911111111', 'student1@example.com', N'Ha Noi'),
(3, N'Tran Thi B', N'Nu', '2004-05-20', '001204000002', N'FPT University', '0922222222', 'student2@example.com', N'Ha Noi');

INSERT INTO Rooms(room_code, area, capacity, price, status, image_path)
VALUES
('A101', 22, 4, 2500000, 'EMPTY', NULL),
('A102', 18, 3, 2100000, 'EMPTY', NULL),
('B201', 25, 4, 2800000, 'MAINTENANCE', NULL),
('B202', 20, 2, 2300000, 'EMPTY', NULL),
('C301', 28, 5, 3200000, 'EMPTY', NULL),
('C302', 16, 2, 1900000, 'EMPTY', NULL);
