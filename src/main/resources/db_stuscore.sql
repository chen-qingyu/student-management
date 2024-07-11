-- 表 `eproject` 的创建和数据插入
CREATE TABLE eproject (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL,
  comm TEXT NOT NULL
);

INSERT INTO eproject (id, name, comm) VALUES 
(1, '语文', '语文考试'),
(2, '数学', '数学考试'),
(3, '英语', '英语考试'),
(4, '物理', '物理考试'),
(5, '化学', '化学考试'),
(6, '生物', '生物考试'),
(7, '历史', '历史考试'),
(8, '地理', '地理考试'),
(9, '政治', '政治考试'),
(10, '体育', '体育考试');

-- 表 `etype` 的创建和数据插入
CREATE TABLE etype (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL,
  comm TEXT NOT NULL
);

INSERT INTO etype (id, name, comm) VALUES 
(1, '期中考试', '对期中考试进行归档'),
(2, '期末考试', '对期末考试进行归档'),
(3, '月末考核', '对月末考核进行归档');

-- 表 `exam` 的创建和数据插入
CREATE TABLE exam (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL,
  etime TEXT NOT NULL,
  intro TEXT NOT NULL,
  epid INTEGER NOT NULL,
  etid INTEGER NOT NULL,
  gid INTEGER NOT NULL
);

INSERT INTO exam (id, name, etime, intro, epid, etid, gid) VALUES 
(1, '一年级语文月考', '2021-05-18', '这是一年级的月考', 1, 3, 1),
(2, '一年级数学月考', '2021-05-18', '这是一年级的月考', 2, 3, 1),
(3, '一年级英语月考', '2021-05-18', '这是一年级的月考', 3, 3, 2),
(4, '一年级物理月考', '2021-05-18', '这是一年级的月考', 4, 3, 2),
(5, '高等数学', '2021-05-18', '高等数学', 2, 2, 6);

-- 表 `grade` 的创建和数据插入
CREATE TABLE grade (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL,
  comm TEXT NOT NULL
);

INSERT INTO grade (id, name, comm) VALUES 
(1, '一年级一班', '这是一年级的一班'),
(2, '一年级二班', '这是一年级的二班'),
(4, '二年级一班', '这是二年级的一班'),
(5, '二年级二班', '这是二年级的二班'),
(6, '三年级卓工班', '这是三年级的尖子班');

-- 表 `score` 的创建和数据插入
CREATE TABLE score (
  eid INTEGER NOT NULL,
  sid INTEGER NOT NULL,
  score REAL NOT NULL,
  PRIMARY KEY (eid, sid)
);

INSERT INTO score (eid, sid, score) VALUES 
(1, 1, 97),
(1, 2, 60),
(1, 3, 99),
(1, 4, 61),
(1, 5, 33),
(2, 3, 100),
(2, 4, 60),
(3, 5, 74),
(3, 6, 75),
(4, 5, 89),
(4, 6, 87),
(5, 1, 98),
(5, 2, 99);

-- 表 `student` 的创建和数据插入
CREATE TABLE student (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  name TEXT NOT NULL,
  sex INTEGER,
  age INTEGER,
  comm TEXT NOT NULL,
  gid INTEGER NOT NULL
);

INSERT INTO student (id, name, sex, age, comm, gid) VALUES 
(1, '张翔宇', 0, 23, '好学生', 6),
(2, '陈青羽', 0, 22, '好学生', 6),
(3, '易瑞童', 0, 21, '好学生', 1),
(4, '多福', 0, 22, '好学生', 1),
(5, '吴博臣', 0, 21, '好学生', 2),
(6, '李丽江', 1, 21, '好学生', 2),
(7, '马嘉欢', 0, 22, '好学生', 4),
(8, '曹宇晗', 0, 22, '好学生', 4),
(11, '韩雪琳', 1, 22, '好学生', 5),
(12, '周树林', 0, 22, '好学生', 5);

-- 表 `user` 的创建和数据插入
CREATE TABLE user (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  username TEXT NOT NULL,
  password TEXT NOT NULL,
  type INTEGER NOT NULL,
  createtime TEXT NOT NULL,
  comm TEXT NOT NULL
);

INSERT INTO user (id, username, password, type, createtime, comm) VALUES 
(1, '管理员张老师', '123456', 0, '2021-03-29 11:10:56', '这是系统管理员'),
(5, '杨丽老师', '123456', 1, '2021-05-07 00:16:27', '杨丽老师'),
(6, '刘远社老师', '123456', 1, '2021-05-07 00:16:53', '刘远社老师'),
(7, '王术群老师', '123456', 1, '2021-05-07 00:17:04', '王术群老师'),
(8, '王欣强老师', '123456', 1, '2021-05-07 00:17:19', '王欣强'),
(9, '杨悦老师', '123456', 1, '2021-05-07 00:17:27', '杨悦老师');
