CREATE DATABASE StudentDormManagementDB;
GO
USE StudentDormManagementDB;
GO

--Bảng Users
CREATE TABLE Users (
    user_id INT IDENTITY(1,1) PRIMARY KEY,

    username VARCHAR(50) UNIQUE NOT NULL,

    password VARCHAR(255) NOT NULL,

    role VARCHAR(20)
        CHECK(role IN ('OWNER','STUDENT')),

    created_at DATETIME DEFAULT GETDATE()
);

--Bảng Students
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

    FOREIGN KEY(user_id)
    REFERENCES Users(user_id)

);

--Bảng Rooms
CREATE TABLE Rooms(

    room_id INT IDENTITY(1,1) PRIMARY KEY,

    room_code VARCHAR(20),

    area FLOAT,

    capacity INT,

    price DECIMAL(12,2),

    status VARCHAR(20)
        CHECK(status IN
        ('EMPTY',
         'RENTED',
         'MAINTENANCE'))

);

--Bảng Contracts
CREATE TABLE Contracts(

    contract_id INT IDENTITY(1,1) PRIMARY KEY,

    student_id INT,

    room_id INT,

    start_date DATE,

    end_date DATE,

    deposit DECIMAL(12,2),

    status VARCHAR(20)
        CHECK(status IN
        ('ACTIVE',
         'EXPIRED',
         'CANCELLED')),

    FOREIGN KEY(student_id)
        REFERENCES Students(student_id),

    FOREIGN KEY(room_id)
        REFERENCES Rooms(room_id)

);
--Bảng Utilities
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

    FOREIGN KEY(room_id)
        REFERENCES Rooms(room_id)

);

--Bảng Bills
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

    status VARCHAR(20)
        CHECK(status IN
        ('UNPAID',
         'PAID',
         'OVERDUE')),

    FOREIGN KEY(room_id)
        REFERENCES Rooms(room_id)

);

--Bảng Assets
CREATE TABLE Assets(

    asset_id INT IDENTITY(1,1) PRIMARY KEY,

    room_id INT,

    name NVARCHAR(100),

    quantity INT,

    status NVARCHAR(50),

    purchase_date DATE,

    FOREIGN KEY(room_id)
        REFERENCES Rooms(room_id)

);

--Bảng Notifications
CREATE TABLE Notifications(

    notification_id INT IDENTITY(1,1) PRIMARY KEY,

    title NVARCHAR(200),

    content NVARCHAR(MAX),

    created_at DATETIME DEFAULT GETDATE()

);

--Bảng MaintenanceRequests
CREATE TABLE MaintenanceRequests(

    request_id INT IDENTITY(1,1) PRIMARY KEY,

    student_id INT,

    room_id INT,

    description NVARCHAR(MAX),

    status VARCHAR(20)
        CHECK(status IN
        ('PENDING',
         'PROCESSING',
         'DONE')),

    created_at DATETIME DEFAULT GETDATE(),

    FOREIGN KEY(student_id)
        REFERENCES Students(student_id),

    FOREIGN KEY(room_id)
        REFERENCES Rooms(room_id)

);

-- SAMPLE DATA ---

INSERT INTO Users (username, password, role) VALUES ('phuc_test', '123456', 'STUDENT');
-- Nhớ chạy lệnh này trước để lấy user_id (giả sử sinh ra user_id = 1)

INSERT INTO Students (user_id, full_name, gender, dob, cccd, school, phone, email, address, avatar) 
VALUES (1, N'Thiên Phúc', N'Nam', '2005-05-20', '0123456789', N'FPT University', '0987654321', 'catphuc2005@gmail.com', N'Hà Nội', 'avatar.png');

select * from Students
