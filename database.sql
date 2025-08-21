CREATE DATABASE uas_praktikum_pbo_gui;

USE uas_praktikum_pbo_gui;


DROP TABLE admins;

CREATE TABLE admins
(
    admin_id            INT AUTO_INCREMENT,
    username            VARCHAR(100) NOT NULL,
    fullname            VARCHAR(100) NOT NULL,
    email               VARCHAR(100) NOT NULL,
    password            VARCHAR(100) NOT NULL,
    PRIMARY KEY (admin_id)
)

DROP TABLE users;

CREATE TABLE users
(
    user_id             INT AUTO_INCREMENT,
    username            VARCHAR(100) NOT NULL,
    fullname            VARCHAR(100) NOT NULL,
    email               VARCHAR(100) NOT NULL,
    password            VARCHAR(100) NOT NULL,
    PRIMARY KEY (user_id)
) ENGINE InnoDB;

DROP TABLE exams

CREATE TABLE exams
(
    exam_id             INT AUTO_INCREMENT,
    exam_title          VARCHAR(100) NOT NULL,
    date_from           DATE,
    date_to             DATE,
    hour_from           INT,
    hour_to             INT,
    minute_from         INT,
    minute_to           INT,
    time_minute         INT,
    status              VARCHAR(100) NOT NULL,
    admin_id            INT,
    PRIMARY KEY (exam_id),
    FOREIGN KEY (admin_id) REFERENCES admins(admin_id)
) ENGINE InnoDB;

DROP TABLE questions;

CREATE TABLE questions
(
    question_id             INT AUTO_INCREMENT,
    question                VARCHAR(500) NOT NULL,
    choice_answer           VARCHAR(1000) NOT NULL,
    correct_answer_index    INT NOT NULL,
    correct_answer          VARCHAR(255) NOT NULL,
    exam_id                 INT,

    PRIMARY KEY (question_id),
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id)
) ENGINE InnoDB;

SELECT * FROM questions WHERE exam_id = 3;

DROP TABLE user_exams;

CREATE TABLE user_exams
(
    user_exam_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    exam_id INT,
    is_completed BOOLEAN DEFAULT FALSE,
    wrong_answer INT,
    correct_answer INT,
    total_question INT,
    score DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (exam_id) REFERENCES exams(exam_id)
) ENGINE InnoDB;

