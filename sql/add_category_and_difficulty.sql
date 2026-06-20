-- =============================================
-- 题目分类功能 - 数据库修改脚本
-- =============================================

-- 1. 创建题目分类表 question_category
CREATE TABLE IF NOT EXISTS `question_category` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `category_name` varchar(100) NOT NULL COMMENT '分类名称',
  `parent_id` int(11) DEFAULT '0' COMMENT '父分类ID，0表示顶级分类',
  `sort_order` int(11) DEFAULT '0' COMMENT '排序序号',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `creator` int(11) DEFAULT NULL COMMENT '创建人',
  `operate_time` datetime DEFAULT NULL COMMENT '最后修改时间',
  `operator` int(11) DEFAULT NULL COMMENT '最后修改人',
  `delete_flag` tinyint(4) DEFAULT '1' COMMENT '1代表正常，0代表删除',
  PRIMARY KEY (`id`),
  KEY `idx_parent_id` (`parent_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8 COMMENT='题目分类表';

-- 2. 在 paper_info 表添加 category_id 字段（分类ID）
ALTER TABLE `paper_info`
  ADD COLUMN `category_id` int(11) DEFAULT NULL COMMENT '分类ID' AFTER `time_limit`;

-- 3. 在 paper_info 表添加 difficulty 字段（难度: 1简单 2中等 3困难）
ALTER TABLE `paper_info`
  ADD COLUMN `difficulty` int(11) DEFAULT NULL COMMENT '难度: 1简单 2中等 3困难' AFTER `category_id`;

-- 4. 插入一些默认的分类数据
INSERT INTO `question_category` (`category_name`, `parent_id`, `sort_order`, `create_time`, `delete_flag`) VALUES
('Java基础', 0, 1, NOW(), 1),
('Web开发', 0, 2, NOW(), 1),
('数据库', 0, 3, NOW(), 1),
('操作系统', 0, 4, NOW(), 1),
('数据结构与算法', 0, 5, NOW(), 1),
('面向对象', 1, 1, NOW(), 1),
('集合框架', 1, 2, NOW(), 1),
('异常处理', 1, 3, NOW(), 1),
('HTML/CSS', 2, 1, NOW(), 1),
('JavaScript', 2, 2, NOW(), 1),
('Servlet/JSP', 2, 3, NOW(), 1),
('MySQL', 3, 1, NOW(), 1),
('JDBC', 3, 2, NOW(), 1);
