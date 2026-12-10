USE FootballDB;
GO

INSERT INTO Players
(firstName, lastName, team, position, nationality, age, shirtNumber)
VALUES
(N'Lionel', N'Messi', N'Inter Miami', N'Forward', N'Argentina', 37, 10),
(N'Cristiano', N'Ronaldo', N'Al Nassr', N'Forward', N'Portugal', 40, 7),
(N'Kylian', N'Mbappe', N'Real Madrid', N'Forward', N'France', 26, 9),
(N'Erling', N'Haaland', N'Manchester City', N'Forward', N'Norway', 24, 9),
(N'Vinicius', N'Junior', N'Real Madrid', N'Forward', N'Brazil', 24, 7),
(N'Jude', N'Bellingham', N'Real Madrid', N'Midfielder', N'England', 21, 5),
(N'Kevin', N'De Bruyne', N'Manchester City', N'Midfielder', N'Belgium', 33, 17),
(N'Mohamed', N'Salah', N'Liverpool', N'Forward', N'Egypt', 32, 11),
(N'Harry', N'Kane', N'Bayern Munich', N'Forward', N'England', 31, 9),
(N'Robert', N'Lewandowski', N'Barcelona', N'Forward', N'Poland', 36, 9),
(N'Virgil', N'van Dijk', N'Liverpool', N'Defender', N'Netherlands', 33, 4),
(N'Thibaut', N'Courtois', N'Real Madrid', N'Goalkeeper', N'Belgium', 32, 1),
(N'Bukayo', N'Saka', N'Arsenal', N'Forward', N'England', 23, 7),
(N'Lamine', N'Yamal', N'Barcelona', N'Forward', N'Spain', 17, 19),
(N'Jamal', N'Musiala', N'Bayern Munich', N'Midfielder', N'Germany', 22, 42);

SELECT * FROM Players ORDER BY id;