-- ================================================
-- 学生管理系统 - 测试数据
-- ================================================

-- ------------------------------
-- 1. 插入班级数据
-- ------------------------------
INSERT INTO class (id, name) VALUES 
('C001', '软件工程2301班'),
('C002', '软件工程2302班'),
('C003', '计算机科学2301班');

-- ------------------------------
-- 2. 插入学生数据
-- ------------------------------
INSERT INTO student (id, name, score, class_id) VALUES 
('S001', '张三', 95, 'C001'),
('S002', '李四', 88, 'C001'),
('S003', '王五', 92, 'C002'),
('S004', '赵六', 85, 'C002'),
('S005', '钱七', 90, 'C003'),
('S006', '孙八', 87, 'C003'),
('S007', '周九', 93, 'C001'),
('S008', '吴十', 86, 'C002');

-- ------------------------------
-- 3. 插入课程数据
-- ------------------------------
INSERT INTO course (id, name) VALUES 
('CO001', '高等数学'),
('CO002', 'Java编程'),
('CO003', '数据结构'),
('CO004', '数据库原理'),
('CO005', '操作系统');

-- ------------------------------
-- 4. 插入学生选课数据
-- ------------------------------
INSERT INTO student_course (student_id, course_id) VALUES 
('S001', 'CO001'),
('S001', 'CO002'),
('S001', 'CO003'),
('S002', 'CO001'),
('S002', 'CO002'),
('S003', 'CO002'),
('S003', 'CO004'),
('S004', 'CO001'),
('S004', 'CO003'),
('S005', 'CO001'),
('S005', 'CO005'),
('S006', 'CO002'),
('S006', 'CO004'),
('S007', 'CO001'),
('S007', 'CO002'),
('S007', 'CO005'),
('S008', 'CO003'),
('S008', 'CO004');

-- ------------------------------
-- 5. 插入测试用户（密码已加密：123456）
-- ------------------------------
INSERT INTO user (id, password) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq'),
('test', '$2a$10$N9qo8uLOickgx2ZMRZoMye.IjzqAKL9xL5jvMFVdNJHvGCgTq/VEq');

-- ================================================
-- 查询测试用例
-- ================================================

-- 查询所有学生
SELECT * FROM student;

-- 查询学生及其班级信息
SELECT s.*, c.name as className 
FROM student s 
LEFT JOIN class c ON s.class_id = c.id;

-- 查询学生及其课程
SELECT s.id, s.name, c.name as course_name 
FROM student s 
LEFT JOIN student_course sc ON s.id = sc.student_id 
LEFT JOIN course c ON sc.course_id = c.id 
WHERE s.id = 'S001';

-- 条件查询（姓名模糊匹配）
SELECT * FROM student WHERE name LIKE '%张%';

-- 条件查询（分数大于90）
SELECT * FROM student WHERE score > 90;

-- 统计各班级学生人数
SELECT c.name as className, COUNT(s.id) as studentCount 
FROM class c 
LEFT JOIN student s ON c.id = s.class_id 
GROUP BY c.id;

-- 统计各课程选课人数
SELECT co.name as courseName, COUNT(sc.student_id) as studentCount 
FROM course co 
LEFT JOIN student_course sc ON co.id = sc.course_id 
GROUP BY co.id;