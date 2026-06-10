INSERT INTO client (name) VALUES
('Alice'), ('Bob'), ('Carol'), ('David'), ('Eva'),
('Frank'), ('Grace'), ('Hank'), ('Iris'), ('Jack');

INSERT INTO planet (id, name) VALUES
('MARS', 'Mars'),
('EARTH', 'Earth'),
('VEN', 'Venus'),
('JUP', 'Jupiter'),
('SAT', 'Saturn');

INSERT INTO ticket (created_at, client_id, from_planet_id, to_planet_id) VALUES
('2024-01-01 10:00:00', 1, 'EARTH', 'MARS'),
('2024-01-02 11:00:00', 2, 'MARS',  'VEN'),
('2024-01-03 12:00:00', 3, 'VEN',   'JUP'),
('2024-01-04 13:00:00', 4, 'JUP',   'SAT'),
('2024-01-05 14:00:00', 5, 'SAT',   'EARTH'),
('2024-01-06 15:00:00', 6, 'EARTH', 'VEN'),
('2024-01-07 16:00:00', 7, 'VEN',   'MARS'),
('2024-01-08 17:00:00', 8, 'MARS',  'SAT'),
('2024-01-09 18:00:00', 9, 'SAT',   'JUP'),
('2024-01-10 19:00:00',10, 'JUP',   'EARTH');