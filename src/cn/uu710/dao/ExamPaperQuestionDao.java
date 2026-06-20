package cn.uu710.dao;

import cn.uu710.domain.ExamPaperQuestion;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 试卷-题目关联 DAO
 */
public class ExamPaperQuestionDao {

    /**
     * 批量添加试卷题目关联
     */
    public int batchAdd(List<ExamPaperQuestion> list) throws SQLException {
        String sql = "INSERT INTO exam_paper_question(exam_paper_id, question_id) VALUES(?,?)";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        int totalRows = 0;
        try {
            pstat = conn.prepareStatement(sql);
            for (ExamPaperQuestion epq : list) {
                pstat.setInt(1, epq.getExamPaperId());
                pstat.setInt(2, epq.getQuestionId());
                pstat.addBatch();
            }
            int[] results = pstat.executeBatch();
            for (int r : results) {
                totalRows += r;
            }
            return totalRows;
        } finally {
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 根据试卷ID删除所有题目关联
     */
    public int deleteByPaperId(Integer examPaperId) throws SQLException {
        String sql = "DELETE FROM exam_paper_question WHERE exam_paper_id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, examPaperId);
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 根据试卷ID获取所有关联的题目ID
     */
    public List<Integer> getQuestionIdsByPaperId(Integer examPaperId) throws SQLException {
        String sql = "SELECT question_id FROM exam_paper_question WHERE exam_paper_id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, examPaperId);
            rs = pstat.executeQuery();
            List<Integer> list = new ArrayList<>();
            while (rs.next()) {
                list.add(rs.getInt("question_id"));
            }
            return list;
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 根据试卷ID获取所有关联对象
     */
    public List<ExamPaperQuestion> getByPaperId(Integer examPaperId) throws SQLException {
        String sql = "SELECT * FROM exam_paper_question WHERE exam_paper_id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, examPaperId);
            rs = pstat.executeQuery();
            List<ExamPaperQuestion> list = new ArrayList<>();
            while (rs.next()) {
                ExamPaperQuestion epq = new ExamPaperQuestion();
                epq.setId(rs.getInt("id"));
                epq.setExamPaperId(rs.getInt("exam_paper_id"));
                epq.setQuestionId(rs.getInt("question_id"));
                list.add(epq);
            }
            return list;
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }
}
