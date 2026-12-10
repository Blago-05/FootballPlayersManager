USE FootballDB;
GO

CREATE TABLE Players (
    id INT PRIMARY KEY IDENTITY(1,1),
    firstName NVARCHAR(50) NOT NULL,
    lastName NVARCHAR(50) NOT NULL,
    team NVARCHAR(50) NOT NULL,
    position NVARCHAR(30) NOT NULL,
    nationality NVARCHAR(50) NOT NULL,
    age INT NOT NULL,
    shirtNumber INT NOT NULL
);