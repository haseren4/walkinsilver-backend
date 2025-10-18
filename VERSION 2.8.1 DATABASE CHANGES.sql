CREATE TABLE software_script 
(
	id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    download_link VARCHAR(255),
    size FLOAT
);

CREATE TABLE software_app
(
	id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    download_link VARCHAR(255),
    size FLOAT
);

CREATE TABLE software_program
(
	id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    download_link VARCHAR(255),
    size FLOAT
);

