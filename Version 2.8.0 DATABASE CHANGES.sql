CREATE TABLE degree
(
	id INTEGER AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    degree_level VARCHAR(10) NOT NULL,
    institution VARCHAR(255) NOT NULL,
    start_date DATE NOT NULL,
    complete_date DATE
);
ALTER TABLE wgu_classes ADD
(degree_id Integer(10));


UPDATE wgu_classes
SET degree_id = 1
WHERE id > 0; 


INSERT INTO degree( title, degree_level, institution, start_date ) VALUES
("Bachelor of Science, Software Engineering", "Bachelor", "Western Governors University", '2023-10-01');



ALTER TABLE wgu_classes ADD (degree_id Integer(10));