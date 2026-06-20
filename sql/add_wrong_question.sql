-- 创建错题本表
CREATE TABLE IF NOT EXISTS wrong_question (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_num INT NOT NULL COMMENT '学号',
    question_num_id INT NOT NULL COMMENT '题目ID',
    student_answer VARCHAR(10) COMMENT '学生答案',
    correct_answer VARCHAR(10) COMMENT '正确答案',
    create_time DATETIME DEFAULT NULL COMMENT '创建时间',
    delete_flag INT DEFAULT 0 COMMENT '删除标志 0正常 1已删除'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='错题本';

-- 创建索引
CREATE INDEX idx_wrong_question_student ON wrong_question(student_num);
CREATE INDEX idx_wrong_question_student_question ON wrong_question(student_num, question_num_id);
