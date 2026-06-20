package cn.uu710.dao;

import cn.uu710.domain.ScoreHistory;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 成绩历史记录 DAO
 */
public class ScoreHistoryDao {

    /**
     * 查询某学生的所有成绩记录（按考试时间升序，用于趋势图）
     */
    public List<ScoreHistory> findByStudentNum(int studentNum) throws SQLException {
        List<ScoreHistory> list = new ArrayList<>();
        String sql = "SELECT * FROM score_history "
                + "WHERE student_num = ? AND delete_flag = 0 "
                + "ORDER BY exam_time ASC";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, studentNum);
            rs = pstat.executeQuery();
            while (rs.next()) {
                ScoreHistory sh = new ScoreHistory();
                sh.setId(rs.getInt("id"));
                sh.setStudentNum(rs.getInt("student_num"));
                sh.setExamPaperId(rs.getInt("exam_paper_id"));
                sh.setScore(rs.getInt("score"));
                sh.setTotalScore(rs.getInt("total_score"));
                sh.setExamTime(rs.getTimestamp("exam_time"));
                sh.setExamName(rs.getString("exam_name"));
                sh.setDeleteFlag(rs.getInt("delete_flag"));
                sh.setCreateTime(rs.getTimestamp("create_time"));
                list.add(sh);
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
     * 添加成绩记录
     */
    public int add(ScoreHistory scoreHistory) throws SQLException {
        String sql = "INSERT INTO score_history(student_num, exam_paper_id, score, total_score, "
                + "exam_time, exam_name, delete_flag, create_time) "
                + "VALUES(?, ?, ?, ?, ?, ?, 0, now())";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, scoreHistory.getStudentNum());
            if (scoreHistory.getExamPaperId() != null) {
                pstat.setInt(2, scoreHistory.getExamPaperId());
            } else {
                pstat.setNull(2, java.sql.Types.INTEGER);
            }
            pstat.setInt(3, scoreHistory.getScore());
            pstat.setInt(4, scoreHistory.getTotalScore());
            if (scoreHistory.getExamTime() != null) {
                pstat.setTimestamp(5, new java.sql.Timestamp(scoreHistory.getExamTime().getTime()));
            } else {
                pstat.setTimestamp(5, new java.sql.Timestamp(System.currentTimeMillis()));
            }
            pstat.setString(6, scoreHistory.getExamName() != null ? scoreHistory.getExamName() : "");
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 获取某学生的记录数量
     */
    public int getRecordCount(int studentNum) throws SQLException {
        String sql = "SELECT COUNT(*) AS recordCount FROM score_history "
                + "WHERE student_num = ? AND delete_flag = 0";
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
     * 获取成绩趋势数据（按时间排序，返回日期、得分、总分、考试名称）
     * 用于ECharts图表展示
     */
    public List<ScoreHistory> getScoreTrend(int studentNum) throws SQLException {
        List<ScoreHistory> list = new ArrayList<>();
        String sql = "SELECT id, student_num, exam_paper_id, score, total_score, "
                + "exam_time, exam_name "
                + "FROM score_history "
                + "WHERE student_num = ? AND delete_flag = 0 "
                + "ORDER BY exam_time ASC";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, studentNum);
            rs = pstat.executeQuery();
            while (rs.next()) {
                ScoreHistory sh = new ScoreHistory();
                sh.setId(rs.getInt("id"));
                sh.setStudentNum(rs.getInt("student_num"));
                sh.setExamPaperId(rs.getInt("exam_paper_id"));
                sh.setScore(rs.getInt("score"));
                sh.setTotalScore(rs.getInt("total_score"));
                sh.setExamTime(rs.getTimestamp("exam_time"));
                sh.setExamName(rs.getString("exam_name"));
                list.add(sh);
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
}
