CREATE TABLE IF NOT EXISTS class (
    id      INTEGER PRIMARY KEY AUTOINCREMENT,
    college TEXT    NOT NULL,
    grade   TEXT    NOT NULL,
    class   TEXT    NOT NULL
);

INSERT INTO class (id, college, grade, class) VALUES
    (1, '电子信息学院', '2017级', '一班'),
    (2, '电子信息学院', '2017级', '二班'),
    (3, '电子信息学院', '2017级', '卓工班'),
    (4, '计算机学院', '2017级', '一班'),
    (5, '计算机学院', '2017级', '卓工班');

CREATE TABLE IF NOT EXISTS subject (
    id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT    NOT NULL
                 UNIQUE
);

INSERT INTO subject (id, name) VALUES
    (1, '信号与系统'),
    (2, 'C语言'),
    (3, '电磁场与电磁波'),
    (4, '高等数学'),
    (5, '线性代数');

CREATE TABLE IF NOT EXISTS student (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    name     TEXT    NOT NULL,
    sex      TEXT    NOT NULL,
    class_id INTEGER REFERENCES class (id) 
                     NOT NULL
);

INSERT INTO student (id, name, sex, class_id) VALUES
    (1, '陈青羽', '男', 1),
    (2, '甘静梅', '女', 1),
    (3, '张翔宇', '男', 1),
    (4, '多福', '男', 2),
    (5, '吴博臣', '男', 2),
    (6, '李丽江', '女', 2),
    (7, '易瑞童', '男', 3),
    (8, '曹宇晗', '男', 3),
    (11, '韩雪琳', '女', 5),
    (12, '周树林', '男', 5);

CREATE TABLE IF NOT EXISTS exam (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    subject_id INTEGER REFERENCES subject (id) 
                       NOT NULL,
    date       TEXT    NOT NULL,
    class_id   INTEGER REFERENCES class (id) 
                       NOT NULL
);

INSERT INTO exam (id, subject_id, date, class_id) VALUES
    (1, 1, '2021-01-08', 1),
    (2, 3, '2021-01-10', 1),
    (3, 1, '2021-01-08', 2),
    (4, 5, '2020-06-26', 3),
    (5, 2, '2020-06-22', 5),
    (6, 4, '2020-06-24', 5);

CREATE TABLE IF NOT EXISTS score (
    exam_id    INTEGER REFERENCES exam (id) 
                       NOT NULL,
    student_id INTEGER REFERENCES student (id) 
                       NOT NULL,
    score      REAL    NOT NULL,
    PRIMARY KEY (
        exam_id,
        student_id
    )
);

INSERT INTO score (exam_id, student_id, score) VALUES
    (1, 1, 92.0),
    (1, 2, 88.0),
    (1, 3, 76.0),
    (2, 1, 85.0),
    (2, 2, 91.0),
    (2, 3, 64.0),
    (3, 4, 78.0),
    (3, 5, 83.0),
    (3, 6, 95.0),
    (4, 7, 71.0),
    (4, 8, 88.0),
    (5, 11, 90.0),
    (5, 12, 62.0),
    (6, 11, 86.0),
    (6, 12, 74.0);

CREATE TABLE IF NOT EXISTS user (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT    NOT NULL,
    password TEXT    NOT NULL,
    type     INTEGER NOT NULL
);

INSERT INTO user (id, username, password, type) VALUES
    (1, '管理员张老师', 'pbkdf2$sha256$100000$JximDu+MtqXw5HhXbIwtdw==$Fh13u3T1MBwAYpW/Wxul11GZtyKF55Mp0Wez6Nm62aU=', 0),
    (2, '杨丽老师', 'pbkdf2$sha256$100000$fsT0tigi8bBh53oWyMCEAA==$rmZ9MoV46U6TgvfxiAoo5v1tipaFLFA9rU1adNFH9wo=', 1),
    (3, '刘远社老师', 'pbkdf2$sha256$100000$84073i3IwDDxQg5VhHWOPw==$xqqZk+wzwK+gRC4r1wGfXCZwf6T+QdwClcbfeFbV6ak=', 1),
    (4, '王术群老师', 'pbkdf2$sha256$100000$ol+YYUpMj0qKMMYvmcKtaA==$Rj4HrR+GpwFaKkB4yzEMLtqGkoUYp5jCVp/OhvNv7xg=', 1),
    (5, '王欣强', 'pbkdf2$sha256$100000$zZIpIHlScB13wEkcbQdoBQ==$IKohvt1Os313NUXZKsUK5cpLnKV3hgeTyzubahb9uxc=', 1),
    (6, '杨悦老师', 'pbkdf2$sha256$100000$tH78nt6I5df0DnXaesnTKg==$O3vG8r+NqlPkAwbNxQXDYav3hs8a1rvlgKgAb+BhvjM=', 1);
