-- ========================================
-- 讨论区功能 - 数据库脚本
-- ========================================

-- 创建 discussion 讨论表
CREATE TABLE IF NOT EXISTS `discussion` (
    `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键',
    `question_num_id` int(11) NOT NULL COMMENT '题目ID',
    `student_num` int(11) NOT NULL COMMENT '学号',
    `student_name` varchar(50) DEFAULT NULL COMMENT '学生名称',
    `content` text NOT NULL COMMENT '讨论内容',
    `parent_id` int(11) NOT NULL DEFAULT 0 COMMENT '父评论ID，0表示顶级评论',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `delete_flag` int(11) NOT NULL DEFAULT 1 COMMENT '删除标志：1正常 0删除',
    PRIMARY KEY (`id`),
    KEY `idx_discussion_question` (`question_num_id`),
    KEY `idx_discussion_parent` (`parent_id`),
    KEY `idx_discussion_student` (`student_num`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='讨论区评论表';
