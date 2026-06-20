package cn.uu710.dao;

import cn.uu710.domain.Discussion;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 讨论区DAO
 */
public class DiscussionDao {

    /**
     * 查询某题的所有评论（关联题目内容）
     *
     * @param questionNumId 题目ID
     * @return 评论列表
     * @throws SQLException
     */
    public List<Discussion> findByQuestionNumId(int questionNumId) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT d.*, p.question_content FROM discussion d "
                + "LEFT JOIN paper_info p ON d.question_num_id = p.question_num "
                + "WHERE d.question_num_id = ? AND d.delete_flag = 1 "
                + "ORDER BY d.create_time DESC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, questionNumId);
            rs = stmt.executeQuery();
            List<Discussion> list = new ArrayList<>();
            while (rs.next()) {
                Discussion d = new Discussion();
                d.setId(rs.getInt("id"));
                d.setQuestionNumId(rs.getInt("question_num_id"));
                d.setStudentNum(rs.getInt("student_num"));
                d.setStudentName(rs.getString("student_name"));
                d.setContent(rs.getString("content"));
                d.setParentId(rs.getInt("parent_id"));
                d.setCreateTime(rs.getTimestamp("create_time"));
                d.setDeleteFlag(rs.getInt("delete_flag"));
                d.setQuestionContent(rs.getString("question_content"));
                list.add(d);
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
     * 发表评论
     *
     * @param discussion 评论对象
     * @return 影响行数
     * @throws SQLException
     */
    public int add(Discussion discussion) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "INSERT INTO discussion(question_num_id, student_num, student_name, content, parent_id, create_time, delete_flag) "
                + "VALUES(?, ?, ?, ?, ?, NOW(), 1)";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, discussion.getQuestionNumId());
            stmt.setInt(2, discussion.getStudentNum());
            stmt.setString(3, discussion.getStudentName());
            stmt.setString(4, discussion.getContent());
            stmt.setInt(5, discussion.getParentId());
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 删除评论（逻辑删除）
     *
     * @param id 评论ID
     * @return 影响行数
     * @throws SQLException
     */
    public int delete(int id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "UPDATE discussion SET delete_flag = 0 WHERE id = ?";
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
     * 获取某题的评论数量
     *
     * @param questionNumId 题目ID
     * @return 评论数量
     * @throws SQLException
     */
    public int getRecordCount(int questionNumId) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT COUNT(*) AS recordCount FROM discussion WHERE question_num_id = ? AND delete_flag = 1";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, questionNumId);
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
     * 根据ID获取单条评论
     *
     * @param id 评论ID
     * @return 评论对象
     * @throws SQLException
     */
    public Discussion getById(int id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT d.*, p.question_content FROM discussion d "
                + "LEFT JOIN paper_info p ON d.question_num_id = p.question_num "
                + "WHERE d.id = ? AND d.delete_flag = 1";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                Discussion d = new Discussion();
                d.setId(rs.getInt("id"));
                d.setQuestionNumId(rs.getInt("question_num_id"));
                d.setStudentNum(rs.getInt("student_num"));
                d.setStudentName(rs.getString("student_name"));
                d.setContent(rs.getString("content"));
                d.setParentId(rs.getInt("parent_id"));
                d.setCreateTime(rs.getTimestamp("create_time"));
                d.setDeleteFlag(rs.getInt("delete_flag"));
                d.setQuestionContent(rs.getString("question_content"));
                return d;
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
