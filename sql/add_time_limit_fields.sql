-- ============================================================
-- 限时考试功能 - 数据库修改脚本
-- ============================================================

-- 1. 在 paper_info 表添加 time_limit 字段（考试时长，单位分钟）
ALTER TABLE paper_info ADD COLUMN time_limit INT DEFAULT 90 COMMENT '考试时长，单位分钟';

-- 2. 在 student_answer 表添加 start_time 和 submit_time 字段
ALTER TABLE student_answer ADD COLUMN start_time DATETIME DEFAULT NULL COMMENT '考试开始时间';
ALTER TABLE student_answer ADD COLUMN submit_time DATETIME DEFAULT NULL COMMENT '考试提交时间';
