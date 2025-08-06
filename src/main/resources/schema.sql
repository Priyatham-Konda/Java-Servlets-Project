CREATE TABLE IF NOT EXISTS movies (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    language VARCHAR(50) NOT NULL,
    genre VARCHAR(50) NOT NULL,
    release_year INTEGER NOT NULL,
    date_watched DATE,
    rating INTEGER,
    CONSTRAINT rating_range CHECK (rating IS NULL OR (rating >= 1 AND rating <= 10)),
    CONSTRAINT valid_release_year CHECK (release_year <= EXTRACT(YEAR FROM CURRENT_DATE))
);

INSERT INTO movies (title, language, genre, release_year)
VALUES ('The Matrix', 'English', 'Science Fiction', 1999);