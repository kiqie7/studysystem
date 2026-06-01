-- =============================================
-- Tlias Web Management 数据库初始化脚本
-- 数据库: tlias
-- =============================================

-- 1. 员工工作经历表
CREATE TABLE IF NOT EXISTS emp_expr(
    id INT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT 'ID, 主键',
    emp_id INT UNSIGNED COMMENT '员工ID',
    begin DATE COMMENT '开始时间',
    end DATE COMMENT '结束时间',
    company VARCHAR(50) COMMENT '公司名称',
    job VARCHAR(50) COMMENT '职位'
) COMMENT '工作经历';

-- 2. 班级表
CREATE TABLE IF NOT EXISTS clazz(
    id INT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT 'ID,主键',
    name VARCHAR(30) NOT NULL UNIQUE COMMENT '班级名称',
    room VARCHAR(20) COMMENT '班级教室',
    begin_date DATE NOT NULL COMMENT '开课时间',
    end_date DATE NOT NULL COMMENT '结课时间',
    master_id INT UNSIGNED COMMENT '班主任ID, 关联员工表ID',
    subject TINYINT UNSIGNED NOT NULL COMMENT '学科, 1:java, 2:前端, 3:大数据, 4:Python, 5:Go, 6:嵌入式',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '修改时间'
) COMMENT '班级表';

INSERT IGNORE INTO clazz VALUES
(1,'JavaEE就业163期','212','2024-04-30','2024-06-29',10,1,'2024-06-01 17:08:23','2024-06-01 17:39:58'),
(2,'前端就业90期','210','2024-07-10','2024-01-20',3,2,'2024-06-01 17:45:12','2024-06-01 17:45:12'),
(3,'JavaEE就业165期','108','2024-06-15','2024-12-25',6,1,'2024-06-01 17:45:40','2024-06-01 17:45:40'),
(4,'JavaEE就业166期','105','2024-07-20','2024-02-20',20,1,'2024-06-01 17:46:10','2024-06-01 17:46:10'),
(5,'大数据就业58期','209','2024-08-01','2024-02-15',7,3,'2024-06-01 17:51:21','2024-06-01 17:51:21'),
(6,'JavaEE就业167期','325','2024-11-20','2024-05-10',36,1,'2024-11-15 11:35:46','2024-12-13 14:31:24');

-- 3. 学员表
CREATE TABLE IF NOT EXISTS student(
    id INT UNSIGNED PRIMARY KEY AUTO_INCREMENT COMMENT 'ID,主键',
    name VARCHAR(10) NOT NULL COMMENT '姓名',
    no CHAR(10) NOT NULL UNIQUE COMMENT '学号',
    gender TINYINT UNSIGNED NOT NULL COMMENT '性别, 1:男, 2:女',
    phone VARCHAR(11) NOT NULL UNIQUE COMMENT '手机号',
    id_card CHAR(18) NOT NULL UNIQUE COMMENT '身份证号',
    is_college TINYINT UNSIGNED NOT NULL COMMENT '是否来自于院校, 1:是, 0:否',
    address VARCHAR(100) COMMENT '联系地址',
    degree TINYINT UNSIGNED COMMENT '最高学历, 1:初中, 2:高中, 3:大专, 4:本科, 5:硕士, 6:博士',
    graduation_date DATE COMMENT '毕业时间',
    clazz_id INT UNSIGNED NOT NULL COMMENT '班级ID, 关联班级表ID',
    violation_count TINYINT UNSIGNED DEFAULT 0 NOT NULL COMMENT '违纪次数',
    violation_score TINYINT UNSIGNED DEFAULT 0 NOT NULL COMMENT '违纪扣分',
    create_time DATETIME COMMENT '创建时间',
    update_time DATETIME COMMENT '修改时间'
) COMMENT '学员表';

INSERT IGNORE INTO student VALUES
(1,'段誉','2022000001',1,'18800000001','110120000300200001',1,'北京市昌平区建材城西路1号',1,'2021-07-01',2,0,0,'2024-11-14 21:22:19','2024-11-15 16:20:59'),
(2,'萧峰','2022000002',1,'18800210003','110120000300200002',1,'北京市昌平区建材城西路2号',2,'2022-07-01',1,0,0,'2024-11-14 21:22:19','2024-11-14 21:22:19'),
(3,'虚竹','2022000003',1,'18800013001','110120000300200003',1,'北京市昌平区建材城西路3号',2,'2024-07-01',1,0,0,'2024-11-14 21:22:19','2024-11-14 21:22:19'),
(4,'萧远山','2022000004',1,'18800003211','110120000300200004',1,'北京市昌平区建材城西路4号',3,'2024-07-01',1,0,0,'2024-11-14 21:22:19','2024-11-14 21:22:19'),
(5,'阿朱','2022000005',2,'18800160002','110120000300200005',1,'北京市昌平区建材城西路5号',4,'2020-07-01',1,0,0,'2024-11-14 21:22:19','2024-11-14 21:22:19');
