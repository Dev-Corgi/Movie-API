-- Sample data for Movie API testing
-- Insert movies one by one to avoid issues
INSERT INTO movies (title, release_year, director, rating, duration, synopsis, poster_url, created_at, updated_at) VALUES
('The Matrix', 1999, 'The Wachowskis', 8.7, 136, 'A computer programmer is led to fight an underground war against powerful computers who have constructed his entire reality with a system called the Matrix.', 'https://example.com/matrix.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO movies (title, release_year, director, rating, duration, synopsis, poster_url, created_at, updated_at) VALUES
('Inception', 2010, 'Christopher Nolan', 8.8, 148, 'A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.', 'https://example.com/inception.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO movies (title, release_year, director, rating, duration, synopsis, poster_url, created_at, updated_at) VALUES
('The Godfather', 1972, 'Francis Ford Coppola', 9.2, 175, 'The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.', 'https://example.com/godfather.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO movies (title, release_year, director, rating, duration, synopsis, poster_url, created_at, updated_at) VALUES
('Pulp Fiction', 1994, 'Quentin Tarantino', 8.9, 154, 'The lives of two mob hitmen, a boxer, a gangster and his wife intertwine in four tales of violence and redemption.', 'https://example.com/pulpfiction.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO movies (title, release_year, director, rating, duration, synopsis, poster_url, created_at, updated_at) VALUES
('The Dark Knight', 2008, 'Christopher Nolan', 9.0, 152, 'When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests.', 'https://example.com/darkknight.jpg', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert genres for movies
INSERT INTO movie_genres (movie_id, genre) VALUES
(1, 'Action'), (1, 'Sci-Fi'),
(2, 'Action'), (2, 'Sci-Fi'), (2, 'Thriller'),
(3, 'Crime'), (3, 'Drama'),
(4, 'Crime'), (4, 'Drama'),
(5, 'Action'), (5, 'Crime'), (5, 'Drama');

-- Insert cast for movies
INSERT INTO movie_cast (movie_id, cast_member) VALUES
(1, 'Keanu Reeves'), (1, 'Laurence Fishburne'), (1, 'Carrie-Anne Moss'),
(2, 'Leonardo DiCaprio'), (2, 'Marion Cotillard'), (2, 'Tom Hardy'),
(3, 'Marlon Brando'), (3, 'Al Pacino'), (3, 'James Caan'),
(4, 'John Travolta'), (4, 'Uma Thurman'), (4, 'Samuel L. Jackson'),
(5, 'Christian Bale'), (5, 'Heath Ledger'), (5, 'Aaron Eckhart');
