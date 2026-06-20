package cn.uu710.dao;

import cn.uu710.domain.WrongQuestion;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WrongQuestionDao {

    /**
     * 查询某学生的所有错题（带题目详情）
     */
    public List<WrongQuestion> findByStudentNum(int studentNum) throws SQLException {
        List<WrongQuestion> list = new ArrayList<>();
        String sql = "SELECT wq.*, p.question_content, p.question_score "
                + "FROM wrong_question wq "
                + "LEFT JOIN paper_info p ON wq.question_num_id = p.question_num "
                + "WHERE wq.student_num = ? AND wq.delete_flag = 0 "
                + "ORDER BY wq.create_time DESC";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, studentNum);
            rs = pstat.executeQuery();
            while (rs.next()) {
                WrongQuestion wq = new WrongQuestion();
                wq.setId(rs.getInt("id"));
                wq.setStudentNum(rs.getInt("student_num"));
                wq.setQuestionNumId(rs.getInt("question_num_id"));
                wq.setStudentAnswer(rs.getString("student_answer"));
                wq.setCorrectAnswer(rs.getString("correct_answer"));
                wq.setCreateTime(rs.getTimestamp("create_time"));
                wq.setDeleteFlag(rs.getInt("delete_flag"));
                wq.setQuestionContent(rs.getString("question_content"));
                wq.setQuestionScore(rs.getInt("question_score"));
                list.add(wq);
            }
            return list;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 添加错题
     */
    public int add(WrongQuestion wrongQuestion) throws SQLException {
        String sql = "INSERT INTO wrong_question(student_num, question_num_id, student_answer, correct_answer, create_time, delete_flag) "
                + "VALUES(?, ?, ?, ?, now(), 0)";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, wrongQuestion.getStudentNum());
            pstat.setInt(2, wrongQuestion.getQuestionNumId());
            pstat.setString(3, wrongQuestion.getStudentAnswer());
            pstat.setString(4, wrongQuestion.getCorrectAnswer());
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 逻辑删除错题
     */
    public int delete(int id) throws SQLException {
        String sql = "UPDATE wrong_question SET delete_flag = 1 WHERE id = ?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, id);
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 更新错题记录（重做时使用）
     */
    public int update(WrongQuestion wrongQuestion) throws SQLException {
        String sql = "UPDATE wrong_question SET student_answer = ?, correct_answer = ? WHERE id = ?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setString(1, wrongQuestion.getStudentAnswer());
            pstat.setString(2, wrongQuestion.getCorrectAnswer());
            pstat.setInt(3, wrongQuestion.getId());
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 检查某学生的某道题是否已在错题本中
     */
    public boolean exist(int studentNum, int questionNumId) throws SQLException {
        String sql = "SELECT COUNT(*) AS recordCount FROM wrong_question "
                + "WHERE student_num = ? AND question_num_id = ? AND delete_flag = 0";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, studentNum);
            pstat.setInt(2, questionNumId);
            rs = pstat.executeQuery();
            if (rs.next()) {
                return rs.getInt("recordCount") > 0;
            }
            return false;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 获取某学生的错题数量
     */
    public int getRecordCount(int studentNum) throws SQLException {
        String sql = "SELECT COUNT(*) AS recordCount FROM wrong_question WHERE student_num = ? AND delete_flag = 0";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, studentNum);
            rs = pstat.executeQuery();
            if (rs.next()) {
                return rs.getInt("recordCount");
            }
            return 0;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 根据ID获取错题记录
     */
    public WrongQuestion getById(int id) throws SQLException {
        String sql = "SELECT wq.*, p.question_content, p.question_score "
                + "FROM wrong_question wq "
                + "LEFT JOIN paper_info p ON wq.question_num_id = p.question_num "
                + "WHERE wq.id = ? AND wq.delete_flag = 0";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, id);
            rs = pstat.executeQuery();
            if (rs.next()) {
                WrongQuestion wq = new WrongQuestion();
                wq.setId(rs.getInt("id"));
                wq.setStudentNum(rs.getInt("student_num"));
                wq.setQuestionNumId(rs.getInt("question_num_id"));
                wq.setStudentAnswer(rs.getString("student_answer"));
                wq.setCorrectAnswer(rs.getString("correct_answer"));
                wq.setCreateTime(rs.getTimestamp("create_time"));
                wq.setDeleteFlag(rs.getInt("delete_flag"));
                wq.setQuestionContent(rs.getString("question_content"));
                wq.setQuestionScore(rs.getInt("question_score"));
                return wq;
            }
            return null;
        } finally {
            if (rs != null) {
                try { rs.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}
