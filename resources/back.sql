--
-- File generated with SQLiteStudio v3.4.4 on 周六 7月 13 19:44:46 2024
--
-- Text encoding used: UTF-8
--
PRAGMA foreign_keys = off;
BEGIN TRANSACTION;

-- Table: class
DROP TABLE IF EXISTS class;

CREATE TABLE IF NOT EXISTS class (
    id      INTEGER PRIMARY KEY AUTOINCREMENT,
    college TEXT    NOT NULL,
    grade   TEXT    NOT NULL,
    class   TEXT    NOT NULL
);

INSERT INTO class (
                      id,
                      college,
                      grade,
                      class
                  )
                  VALUES (
                      1,
                      '电子信息学院',
                      '2017级',
                      '一班'
                  );

INSERT INTO class (
                      id,
                      college,
                      grade,
                      class
                  )
                  VALUES (
                      2,
                      '电子信息学院',
                      '2017级',
                      '二班'
                  );

INSERT INTO class (
                      id,
                      college,
                      grade,
                      class
                  )
                  VALUES (
                      3,
                      '电子信息学院',
                      '2017级',
                      '卓工班'
                  );

INSERT INTO class (
                      id,
                      college,
                      grade,
                      class
                  )
                  VALUES (
                      4,
                      '计算机学院',
                      '2017级',
                      '一班'
                  );

INSERT INTO class (
                      id,
                      college,
                      grade,
                      class
                  )
                  VALUES (
                      5,
                      '计算机学院',
                      '2017级',
                      '卓工班'
                  );


-- Table: exam
DROP TABLE IF EXISTS exam;

CREATE TABLE IF NOT EXISTS exam (
    id         INTEGER PRIMARY KEY AUTOINCREMENT,
    subject_id INTEGER REFERENCES subject (id) 
                       NOT NULL,
    date       TEXT    NOT NULL,
    class_id   INTEGER REFERENCES class (id) 
                       NOT NULL
);

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     1,
                     1,
                     '2021-03-01',
                     3
                 );

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     2,
                     2,
                     '2021-03-01',
                     3
                 );

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     3,
                     3,
                     '2021-03-01',
                     3
                 );

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     4,
                     4,
                     '2021-03-01',
                     5
                 );

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     5,
                     5,
                     '2021-03-01',
                     5
                 );

INSERT INTO exam (
                     id,
                     subject_id,
                     date,
                     class_id
                 )
                 VALUES (
                     6,
                     2,
                     '2021-03-01',
                     5
                 );


-- Table: score
DROP TABLE IF EXISTS score;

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

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      1,
                      1,
                      99.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      1,
                      2,
                      98.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      1,
                      7,
                      97.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      1,
                      8,
                      96.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      1,
                      11,
                      95.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      4,
                      12,
                      95.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      2,
                      1,
                      99.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      2,
                      2,
                      98.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      2,
                      7,
                      95.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      2,
                      8,
                      98.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      2,
                      11,
                      95.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      5,
                      12,
                      97.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      3,
                      1,
                      100.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      3,
                      2,
                      96.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      3,
                      7,
                      98.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      3,
                      8,
                      99.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      3,
                      11,
                      97.0
                  );

INSERT INTO score (
                      exam_id,
                      student_id,
                      score
                  )
                  VALUES (
                      6,
                      12,
                      94.0
                  );


-- Table: student
DROP TABLE IF EXISTS student;

CREATE TABLE IF NOT EXISTS student (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    name     TEXT    NOT NULL,
    sex      TEXT    NOT NULL,
    class_id INTEGER REFERENCES class (id) 
                     NOT NULL
);

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        1,
                        '陈青羽',
                        '男',
                        5
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        2,
                        '张翔宇',
                        '男',
                        5
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        3,
                        '易瑞童',
                        '男',
                        1
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        4,
                        '多福',
                        '男',
                        1
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        5,
                        '吴博臣',
                        '男',
                        2
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        6,
                        '李丽江',
                        '女',
                        2
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        7,
                        '甘静梅',
                        '女',
                        5
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        8,
                        '曹宇晗',
                        '男',
                        5
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        11,
                        '韩雪琳',
                        '女',
                        5
                    );

INSERT INTO student (
                        id,
                        name,
                        sex,
                        class_id
                    )
                    VALUES (
                        12,
                        '周树林',
                        '男',
                        3
                    );


-- Table: subject
DROP TABLE IF EXISTS subject;

CREATE TABLE IF NOT EXISTS subject (
    id   INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT    NOT NULL
                 UNIQUE
);

INSERT INTO subject (
                        id,
                        name
                    )
                    VALUES (
                        1,
                        '信号与系统'
                    );

INSERT INTO subject (
                        id,
                        name
                    )
                    VALUES (
                        2,
                        'C语言'
                    );

INSERT INTO subject (
                        id,
                        name
                    )
                    VALUES (
                        3,
                        '电磁场与电磁波'
                    );

INSERT INTO subject (
                        id,
                        name
                    )
                    VALUES (
                        4,
                        '高等数学'
                    );

INSERT INTO subject (
                        id,
                        name
                    )
                    VALUES (
                        5,
                        '线性代数'
                    );


-- Table: user
DROP TABLE IF EXISTS user;

CREATE TABLE IF NOT EXISTS user (
    id       INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT    NOT NULL,
    password TEXT    NOT NULL,
    type     INTEGER NOT NULL
);

INSERT INTO user (
                     id,
                     username,
                     password,
                     type
                 )
                 VALUES (
                     1,
                     'admin',
                     '123',
                     0
                 );

INSERT INTO user (
                     id,
                     username,
                     password,
                     type
                 )
                 VALUES (
                     2,
                     '杨丽老师',
                     '123',
                     1
                 );

INSERT INTO user (
                     id,
                     username,
                     password,
                     type
                 )
                 VALUES (
                     3,
                     'test',
                     '123',
                     1
                 );


COMMIT TRANSACTION;
PRAGMA foreign_keys = on;
