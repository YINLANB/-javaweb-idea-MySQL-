-- ========================================
-- 消息推送功能 - 数据库脚本
-- ========================================

-- 创建 message 消息表
DROP TABLE IF EXISTS `message`;
CREATE TABLE `message` (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `title` varchar(200) NOT NULL COMMENT '消息标题',
  `content` text COMMENT '消息内容',
  `sender` int(11) DEFAULT NULL COMMENT '发送者ID',
  `sender_name` varchar(50) DEFAULT NULL COMMENT '发送者名称',
  `receiver` int(11) NOT NULL DEFAULT 0 COMMENT '接收者ID，0表示全体学生',
  `msg_type` int(11) NOT NULL DEFAULT 1 COMMENT '消息类型：1通知 2公告',
  `is_read` int(11) NOT NULL DEFAULT 0 COMMENT '是否已读：0未读 1已读',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `delete_flag` int(11) NOT NULL DEFAULT 1 COMMENT '删除标志：1正常 0删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COMMENT='消息表';

-- 插入一些示例消息数据
INSERT INTO `message` (`title`, `content`, `sender`, `sender_name`, `receiver`, `msg_type`, `is_read`, `create_time`, `delete_flag`) VALUES
('欢迎使用在线答题平台', '亲爱的同学，欢迎使用在线答题平台！请认真答题，祝你取得好成绩。', 1, '管理员', 0, 2, 0, NOW(), 1),
('考试通知', '各位同学，本周五将进行期末考试，请做好准备。考试时间为120分钟，满分100分。', 1, '管理员', 0, 1, 0, NOW(), 1),
('系统维护通知', '系统将于本周六凌晨2:00-6:00进行维护升级，届时将无法访问，请同学们合理安排学习时间。', 1, '管理员', 0, 1, 1, NOW(), 1);
