-- ============================================
-- 防作弊功能 - 数据库修改脚本
-- 在 student_answer 表添加防作弊字段
-- ============================================

-- 添加切屏次数字段
ALTER TABLE student_answer ADD COLUMN switch_count INT DEFAULT 0 COMMENT '切屏次数' AFTER submit_time;

-- 添加作弊标记字段
ALTER TABLE student_answer ADD COLUMN cheat_flag TINYINT DEFAULT 0 COMMENT '作弊标记: 0正常 1疑似作弊' AFTER switch_count;

-- 创建作弊记录查询索引（优化按作弊标记查询的性能）
CREATE INDEX idx_student_answer_cheat_flag ON student_answer(cheat_flag);
