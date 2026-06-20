-- ============================================
-- 随机组卷功能：新建试卷表和试卷-题目关联表
-- ============================================

-- 1. 创建试卷配置表 exam_paper
CREATE TABLE IF NOT EXISTS exam_paper (
    id INT PRIMARY KEY AUTO_INCREMENT,
    paper_name VARCHAR(200) NOT NULL COMMENT '试卷名称',
    question_count INT NOT NULL DEFAULT 10 COMMENT '题目数量',
    total_score INT NOT NULL DEFAULT 100 COMMENT '总分',
    time_limit INT NOT NULL DEFAULT 90 COMMENT '考试时长（分钟）',
    difficulty_level VARCHAR(10) DEFAULT NULL COMMENT '难度等级: easy/medium/hard',
    category_id INT DEFAULT NULL COMMENT '题目分类ID',
    create_time DATETIME DEFAULT NULL COMMENT '创建时间',
    creator INT DEFAULT NULL COMMENT '创建人',
    delete_flag INT DEFAULT 0 COMMENT '删除标志 0-未删除 1-已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='试卷配置表';

-- 2. 创建试卷-题目关联表 exam_paper_question
CREATE TABLE IF NOT EXISTS exam_paper_question (
    id INT PRIMARY KEY AUTO_INCREMENT,
    exam_paper_id INT NOT NULL COMMENT '试卷ID',
    question_id INT NOT NULL COMMENT '题目ID（关联paper_info.id）'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='试卷题目关联表';

-- 3. 为 exam_paper 添加索引
ALTER TABLE exam_paper ADD INDEX idx_paper_delete_flag (delete_flag);
ALTER TABLE exam_paper ADD INDEX idx_paper_category (category_id);

-- 4. 为 exam_paper_question 添加索引
ALTER TABLE exam_paper_question ADD INDEX idx_epq_paper_id (exam_paper_id);
ALTER TABLE exam_paper_question ADD INDEX idx_epq_question_id (question_id);
