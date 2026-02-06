CREATE DATABASE streaming

CREATE TABLE users (
ID int PRIMARY KEY AUTO_INCREMENT,
Name VARCHAR (20),
Email VARCHAR (50)
);

CREATE TABLE movies (
ID int PRIMARY KEY AUTO_INCREMENT,
Name VARCHAR (70),
Score DOUBLE,
release_date VARCHAR(10)
);

CREATE TABLE favourites (
ID INT PRIMARY KEY AUTO_INCREMENT,
user_id INT,
FOREIGN KEY (user_id) REFERENCES users(id),
movie_id INT,
FOREIGN KEY (movie_id) REFERENCES movies(id)
);

INSERT INTO users (name, email) VALUES
('Ole', 'ole@gmail.com'),
('Bent', 'bent@gmail.com'),
('Dorit', 'dorit@gmail.com'),
('Karsten', 'karsten@gmail.com'),
('Henrik', 'henrik@gmail.com');

INSERT INTO movies (name, score, release_date) VALUES
('Avavtar', 7.1, '20/11/2025'),
('Inception', 8.8, '15/03/2024'),
('Interstellar', 8.6, '02/07/2023'),
('The Matrix', 8.7, '18/11/2022'),
('Gladiator', 8.5, '09/05/2021'),
('Titanic', 7.9, '22/12/2020'),
('The Dark Knight', 9.0, '14/08/2024'),
('Jurassic Park', 8.2, '30/06/2019'),
('Forrest Gump', 8.8, '11/01/2022'),
('Star Wars', 8.6, '27/10/2023');

INSERT INTO favourites(user_id, movie_id) VALUES
(1, 5),
(2, 2),
(2, 3),
(3, 9),
(4, 10),
(1, 3),
(3, 3),
(4, 5),
(1, 7),
(1, 6),
(2, 9),
(4, 9);

-- Vores join statement --
SELECT *
FROM movies
JOIN favourites ON movies.id = favourites.movie_id
JOIN users ON users.id = favourites.user_id
WHERE email LIKE '%ole@gmail.com%';







