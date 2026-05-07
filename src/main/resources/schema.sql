-- ============================================================
-- DDL Script — Student Teacher Schema
-- Written manually — Hibernate does NOT create these tables
-- spring.jpa.hibernate.ddl-auto=none
-- ============================================================

-- Drop tables if they exist (order matters — junction table first)
DROP TABLE IF EXISTS student_teacher;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS teacher;

-- ── Table 1: student ──────────────────────────────────────────
CREATE TABLE student (
    id         BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- ── Table 2: teacher ──────────────────────────────────────────
CREATE TABLE teacher (
    id         BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name       VARCHAR(100) NOT NULL,
    subject    VARCHAR(100) NOT NULL,
    email      VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP    DEFAULT CURRENT_TIMESTAMP
);

-- ── Table 3: student_teacher (junction table) ─────────────────
-- Implements Many-to-Many WITHOUT @ManyToMany annotation
-- A student can have many teachers
-- A teacher can have many students
CREATE TABLE student_teacher (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    teacher_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES student(id) ON DELETE CASCADE,
    FOREIGN KEY (teacher_id) REFERENCES teacher(id) ON DELETE CASCADE,
    -- Prevent duplicate relationships
    UNIQUE (student_id, teacher_id)
);

-- ── Sample Data ───────────────────────────────────────────────
INSERT INTO student (name, email) VALUES
    ('Alice Johnson', 'alice@school.com'),
    ('Bob Smith',     'bob@school.com'),
    ('Charlie Brown', 'charlie@school.com');

INSERT INTO teacher (name, subject, email) VALUES
    ('Mr. Adams',   'Mathematics', 'adams@school.com'),
    ('Ms. Baker',   'Science',     'baker@school.com'),
    ('Dr. Carter',  'History',     'carter@school.com');

-- Alice has Mr. Adams and Ms. Baker
INSERT INTO student_teacher (student_id, teacher_id) VALUES (1, 1);
INSERT INTO student_teacher (student_id, teacher_id) VALUES (1, 2);

-- Bob has Ms. Baker and Dr. Carter
INSERT INTO student_teacher (student_id, teacher_id) VALUES (2, 2);
INSERT INTO student_teacher (student_id, teacher_id) VALUES (2, 3);

-- Charlie has all three teachers
INSERT INTO student_teacher (student_id, teacher_id) VALUES (3, 1);
INSERT INTO student_teacher (student_id, teacher_id) VALUES (3, 2);
INSERT INTO student_teacher (student_id, teacher_id) VALUES (3, 3);
