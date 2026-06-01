CREATE DATABASE ASSIGNMENT
USE ASSIGNMENT;

-- Create User Table
CREATE TABLE [User] (
    [Id] VARCHAR(255) NOT NULL,
    [Password] VARCHAR(255) NOT NULL,
    [Email] VARCHAR(255) NOT NULL,
    [Fullname] NVARCHAR(255) NOT NULL,
    [Admin] BIT NOT NULL,
    CONSTRAINT PK_User PRIMARY KEY ([Id])
);

-- Create Video Table
CREATE TABLE [Video] (
    [Id] VARCHAR(255) NOT NULL,
    [Title] NVARCHAR(255) NOT NULL, -- Fixed the typo "Titile" from the diagram
    [Poster] VARCHAR(255),
    [Views] INT NOT NULL DEFAULT 0,
    [Description] NVARCHAR(MAX),
    [Active] BIT NOT NULL DEFAULT 1,
    CONSTRAINT PK_Video PRIMARY KEY ([Id])
);

-- Create Favorite Table (Junction Table for Many-to-Many relationship)
CREATE TABLE [Favorite] (
    [Id] BIGINT IDENTITY(1,1) NOT NULL,
    [UserId] VARCHAR(255) NOT NULL,
    [VideoId] VARCHAR(255) NOT NULL,
    [LikeDate] DATE NOT NULL DEFAULT GETDATE(),
    CONSTRAINT PK_Favorite PRIMARY KEY ([Id]),
    CONSTRAINT FK_Favorite_User FOREIGN KEY ([UserId]) REFERENCES [User]([Id]) ON DELETE CASCADE,
    CONSTRAINT FK_Favorite_Video FOREIGN KEY ([VideoId]) REFERENCES [Video]([Id]) ON DELETE CASCADE
);

-- Create Share Table (Junction Table for Many-to-Many relationship)
CREATE TABLE [Share] (
    [Id] BIGINT IDENTITY(1,1) NOT NULL,
    [UserId] VARCHAR(255) NOT NULL,
    [VideoId] VARCHAR(255) NOT NULL,
    [Emails] VARCHAR(MAX) NOT NULL,
    [ShareDate] DATE NOT NULL DEFAULT GETDATE(),
    CONSTRAINT PK_Share PRIMARY KEY ([Id]),
    CONSTRAINT FK_Share_User FOREIGN KEY ([UserId]) REFERENCES [User]([Id]) ON DELETE CASCADE,
    CONSTRAINT FK_Share_Video FOREIGN KEY ([VideoId]) REFERENCES [Video]([Id]) ON DELETE CASCADE
);

INSERT INTO [User] (Id, Password, Email, Fullname, Admin) 
VALUES ('user01', '123', 'nguyenvanuser@gmail.com', N'Nguyễn Văn User', 0);

-- Chèn video
INSERT INTO [Video] (Id, Title, Poster, Views, Description, Active)
VALUES ('V001', N'Học SQL cơ bản', 'sql_basic.jpg', 1200, 
N'Video hướng dẫn các câu lệnh SQL cơ bản dành cho người mới bắt đầu.', 1),

('V002', N'Tìm hiểu JOIN trong SQL', 'sql_join.jpg', 980, 
N'Giải thích INNER JOIN, LEFT JOIN và RIGHT JOIN trong SQL Server.', 1),

('V003', N'Hướng dẫn tạo bảng SQL', 'create_table.jpg', 750, 
N'Video hướng dẫn cách tạo bảng và khai báo khóa chính trong SQL.', 1),

('V004', N'Truy vấn dữ liệu nâng cao', 'advanced_query.jpg', 640, 
N'Học cách sử dụng GROUP BY, HAVING và ORDER BY.', 1),

('V005', N'Kết nối Java với SQL Server', 'java_sql.jpg', 1500, 
N'Hướng dẫn kết nối ứng dụng Java với cơ sở dữ liệu SQL Server.', 1),

('V006', N'Quản lý dữ liệu bằng SQL', 'manage_data.jpg', 860, 
N'Thực hành thêm, sửa, xóa dữ liệu bằng các câu lệnh SQL.', 0);