CREATE DATABASE IF NOT EXISTS movie_booking;
USE movie_booking;

DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS seats;
DROP TABLE IF EXISTS shows;
DROP TABLE IF EXISTS movies;

CREATE TABLE movies (
    movie_id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    genre VARCHAR(80) NOT NULL,
    duration_minutes INT NOT NULL,
    language VARCHAR(50) NOT NULL,
    rating DECIMAL(2,1) DEFAULT 0.0
);

CREATE TABLE shows (
    show_id INT PRIMARY KEY AUTO_INCREMENT,
    movie_id INT NOT NULL,
    show_date DATE NOT NULL,
    show_time TIME NOT NULL,
    screen_name VARCHAR(50) NOT NULL,
    ticket_price DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (movie_id) REFERENCES movies(movie_id)
);

CREATE TABLE seats (
    seat_id INT PRIMARY KEY AUTO_INCREMENT,
    show_id INT NOT NULL,
    seat_number VARCHAR(10) NOT NULL,
    status ENUM('AVAILABLE','BOOKED') DEFAULT 'AVAILABLE',
    UNIQUE(show_id, seat_number),
    FOREIGN KEY (show_id) REFERENCES shows(show_id) ON DELETE CASCADE
);

CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL,
    customer_phone VARCHAR(20) NOT NULL,
    show_id INT NOT NULL,
    seat_id INT NOT NULL,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('CONFIRMED','CANCELLED') DEFAULT 'CONFIRMED',
    FOREIGN KEY (show_id) REFERENCES shows(show_id),
    FOREIGN KEY (seat_id) REFERENCES seats(seat_id)
);

INSERT INTO movies (title,genre,duration_minutes,language,rating) VALUES
('Interstellar','Sci-Fi',169,'English',8.7),
('Inception','Sci-Fi/Thriller',148,'English',8.8),
('Leo','Action',164,'Tamil',7.2),
('Jailer','Action',168,'Tamil',7.1);

INSERT INTO shows (movie_id,show_date,show_time,screen_name,ticket_price) VALUES
(1,CURDATE(),'10:00:00','Screen 1',180.00),
(1,CURDATE(),'18:30:00','Screen 1',220.00),
(2,CURDATE(),'14:00:00','Screen 2',200.00),
(3,CURDATE(),'19:00:00','Screen 3',180.00),
(4,CURDATE(),'21:00:00','Screen 4',160.00);

INSERT INTO seats (show_id,seat_number)
SELECT s.show_id, CONCAT('A',n) FROM shows s
CROSS JOIN (SELECT 1 n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) x;

INSERT INTO seats (show_id,seat_number)
SELECT s.show_id, CONCAT('B',n) FROM shows s
CROSS JOIN (SELECT 1 n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) x;

INSERT INTO seats (show_id,seat_number)
SELECT s.show_id, CONCAT('C',n) FROM shows s
CROSS JOIN (SELECT 1 n UNION SELECT 2 UNION SELECT 3 UNION SELECT 4 UNION SELECT 5) x;

CREATE INDEX idx_show_movie ON shows(movie_id);
CREATE INDEX idx_seat_show_status ON seats(show_id,status);
CREATE INDEX idx_booking_show ON bookings(show_id);
