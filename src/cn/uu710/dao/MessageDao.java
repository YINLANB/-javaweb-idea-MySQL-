package cn.uu710.dao;

import cn.uu710.domain.Message;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 消息DAO
 */
public class MessageDao {

    /**
     * 分页查询所有消息（管理员端）
     *
     * @param page         当前页
     * @param recordOfPage 每页显示条数
     * @return 消息列表
     * @throws SQLException
     */
    public List<Message> findAll(int page, int recordOfPage) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select * from message where delete_flag=1 order by create_time desc limit ?,?";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, (page - 1) * recordOfPage);
            stmt.setInt(2, recordOfPage);
            rs = stmt.executeQuery();
            List<Message> list = new ArrayList<>();
            while (rs.next()) {
                Message msg = new Message();
                msg.setId(rs.getInt("id"));
                msg.setTitle(rs.getString("title"));
                msg.setContent(rs.getString("content"));
                msg.setSender(rs.getInt("sender"));
                msg.setSenderName(rs.getString("sender_name"));
                msg.setReceiver(rs.getInt("receiver"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setIsRead(rs.getInt("is_read"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
                msg.setDeleteFlag(rs.getInt("delete_flag"));
                list.add(msg);
            }
            return list;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 查询某用户收到的消息（学生端，包含全体消息和针对该用户的消息）
     *
     * @param receiver     接收者ID
     * @param page         当前页
     * @param recordOfPage 每页显示条数
     * @return 消息列表
     * @throws SQLException
     */
    public List<Message> findByReceiver(int receiver, int page, int recordOfPage) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select * from message where delete_flag=1 and (receiver=0 or receiver=?) order by create_time desc limit ?,?";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, receiver);
            stmt.setInt(2, (page - 1) * recordOfPage);
            stmt.setInt(3, recordOfPage);
            rs = stmt.executeQuery();
            List<Message> list = new ArrayList<>();
            while (rs.next()) {
                Message msg = new Message();
                msg.setId(rs.getInt("id"));
                msg.setTitle(rs.getString("title"));
                msg.setContent(rs.getString("content"));
                msg.setSender(rs.getInt("sender"));
                msg.setSenderName(rs.getString("sender_name"));
                msg.setReceiver(rs.getInt("receiver"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setIsRead(rs.getInt("is_read"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
                msg.setDeleteFlag(rs.getInt("delete_flag"));
                list.add(msg);
            }
            return list;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 获取某用户收到的消息总数
     *
     * @param receiver 接收者ID
     * @return 总记录数
     * @throws SQLException
     */
    public int getReceiverRecordCount(int receiver) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select count(*) as recordCount from message where delete_flag=1 and (receiver=0 or receiver=?)";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, receiver);
            rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("recordCount");
            }
            return 0;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 发送消息
     *
     * @param message 消息对象
     * @return 影响行数
     * @throws SQLException
     */
    public int add(Message message) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "insert into message(title, content, sender, sender_name, receiver, msg_type, is_read, create_time, delete_flag) values(?, ?, ?, ?, ?, ?, 0, now(), 1)";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, message.getTitle());
            stmt.setString(2, message.getContent());
            stmt.setInt(3, message.getSender());
            stmt.setString(4, message.getSenderName());
            stmt.setInt(5, message.getReceiver());
            stmt.setInt(6, message.getMsgType());
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 标记消息为已读
     *
     * @param id 消息ID
     * @return 影响行数
     * @throws SQLException
     */
    public int markAsRead(int id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "update message set is_read=1 where id=?";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 删除消息（逻辑删除）
     *
     * @param id 消息ID
     * @return 影响行数
     * @throws SQLException
     */
    public int delete(int id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "update message set delete_flag=0 where id=?";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 获取某用户未读消息数
     *
     * @param receiver 接收者ID
     * @return 未读消息数
     * @throws SQLException
     */
    public int getUnreadCount(int receiver) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select count(*) as unreadCount from message where delete_flag=1 and is_read=0 and (receiver=0 or receiver=?)";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, receiver);
            rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("unreadCount");
            }
            return 0;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 获取总记录数（管理员端）
     *
     * @return 总记录数
     * @throws SQLException
     */
    public int getRecordCount() throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select count(*) as recordCount from message where delete_flag=1";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("recordCount");
            }
            return 0;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 根据ID获取消息详情
     *
     * @param id 消息ID
     * @return 消息对象
     * @throws SQLException
     */
    public Message getById(int id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "select * from message where id=?";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                Message msg = new Message();
                msg.setId(rs.getInt("id"));
                msg.setTitle(rs.getString("title"));
                msg.setContent(rs.getString("content"));
                msg.setSender(rs.getInt("sender"));
                msg.setSenderName(rs.getString("sender_name"));
                msg.setReceiver(rs.getInt("receiver"));
                msg.setMsgType(rs.getInt("msg_type"));
                msg.setIsRead(rs.getInt("is_read"));
                msg.setCreateTime(rs.getTimestamp("create_time"));
                msg.setDeleteFlag(rs.getInt("delete_flag"));
                return msg;
            }
            return null;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}
