-- ============================================
-- 成绩历史记录表（用于成绩趋势图）
-- ============================================

CREATE TABLE IF NOT EXISTS score_history (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_num INT NOT NULL COMMENT '学号',
    exam_paper_id INT DEFAULT NULL COMMENT '试卷ID',
    score INT NOT NULL DEFAULT 0 COMMENT '得分',
    total_score INT NOT NULL DEFAULT 0 COMMENT '总分',
    exam_time DATETIME DEFAULT NULL COMMENT '考试时间',
    exam_name VARCHAR(200) DEFAULT '' COMMENT '考试名称',
    delete_flag INT NOT NULL DEFAULT 0 COMMENT '删除标志: 0-正常, 1-已删除',
    create_time DATETIME DEFAULT NULL COMMENT '创建时间',
    creator INT DEFAULT NULL COMMENT '创建人',
    operate_time DATETIME DEFAULT NULL COMMENT '最后修改时间',
    operator INT DEFAULT NULL COMMENT '最后修改人',
    INDEX idx_student_num (student_num),
    INDEX idx_exam_time (exam_time),
    INDEX idx_delete_flag (delete_flag)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='成绩历史记录表';
