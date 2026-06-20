package cn.uu710.dao;

import cn.uu710.domain.ExamPaper;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * 试卷配置 DAO
 */
public class ExamPaperDao {

    /**
     * 分页查询（排除已删除的记录）
     */
    public List<ExamPaper> search(int page, int recordOfPage) throws SQLException {
        List<ExamPaper> list = new ArrayList<>();
        String sql = "SELECT ep.*, qc.category_name, "
                + "(SELECT COUNT(*) FROM exam_paper_question epq WHERE epq.exam_paper_id = ep.id) AS question_num_count "
                + "FROM exam_paper ep "
                + "LEFT JOIN question_category qc ON ep.category_id = qc.id "
                + "WHERE ep.delete_flag = 0 "
                + "ORDER BY ep.create_time DESC LIMIT ?,?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, (page - 1) * recordOfPage);
            pstat.setInt(2, recordOfPage);
            rs = pstat.executeQuery();
            while (rs.next()) {
                ExamPaper paper = new ExamPaper();
                paper.setId(rs.getInt("id"));
                paper.setPaperName(rs.getString("paper_name"));
                paper.setQuestionCount(rs.getInt("question_count"));
                paper.setTotalScore(rs.getInt("total_score"));
                paper.setTimeLimit(rs.getInt("time_limit"));
                paper.setDifficultyLevel(rs.getString("difficulty_level"));
                paper.setCategoryId(rs.getInt("category_id"));
                paper.setCategoryName(rs.getString("category_name"));
                paper.setQuestionNumCount(rs.getInt("question_num_count"));
                paper.setCreateTime(rs.getTimestamp("create_time"));
                paper.setCreator(rs.getInt("creator"));
                list.add(paper);
            }
            return list;
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 获取记录总数（排除已删除的记录）
     */
    public int getRecordCount() throws SQLException {
        String sql = "SELECT COUNT(*) AS recordCount FROM exam_paper WHERE delete_flag = 0";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            rs = pstat.executeQuery();
            rs.next();
            return rs.getInt("recordCount");
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 根据ID获取试卷信息
     */
    public ExamPaper getById(Integer id) throws SQLException {
        String sql = "SELECT ep.*, qc.category_name, "
                + "(SELECT COUNT(*) FROM exam_paper_question epq WHERE epq.exam_paper_id = ep.id) AS question_num_count "
                + "FROM exam_paper ep "
                + "LEFT JOIN question_category qc ON ep.category_id = qc.id "
                + "WHERE ep.id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, id);
            rs = pstat.executeQuery();
            if (rs.next()) {
                ExamPaper paper = new ExamPaper();
                paper.setId(rs.getInt("id"));
                paper.setPaperName(rs.getString("paper_name"));
                paper.setQuestionCount(rs.getInt("question_count"));
                paper.setTotalScore(rs.getInt("total_score"));
                paper.setTimeLimit(rs.getInt("time_limit"));
                paper.setDifficultyLevel(rs.getString("difficulty_level"));
                paper.setCategoryId(rs.getInt("category_id"));
                paper.setCategoryName(rs.getString("category_name"));
                paper.setQuestionNumCount(rs.getInt("question_num_count"));
                paper.setCreateTime(rs.getTimestamp("create_time"));
                paper.setCreator(rs.getInt("creator"));
                return paper;
            }
            return null;
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 获取所有可用试卷（学生端）
     */
    public List<ExamPaper> findAllAvailable() throws SQLException {
        List<ExamPaper> list = new ArrayList<>();
        String sql = "SELECT ep.*, qc.category_name, "
                + "(SELECT COUNT(*) FROM exam_paper_question epq WHERE epq.exam_paper_id = ep.id) AS question_num_count "
                + "FROM exam_paper ep "
                + "LEFT JOIN question_category qc ON ep.category_id = qc.id "
                + "WHERE ep.delete_flag = 0 "
                + "ORDER BY ep.create_time DESC";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            rs = pstat.executeQuery();
            while (rs.next()) {
                ExamPaper paper = new ExamPaper();
                paper.setId(rs.getInt("id"));
                paper.setPaperName(rs.getString("paper_name"));
                paper.setQuestionCount(rs.getInt("question_count"));
                paper.setTotalScore(rs.getInt("total_score"));
                paper.setTimeLimit(rs.getInt("time_limit"));
                paper.setDifficultyLevel(rs.getString("difficulty_level"));
                paper.setCategoryId(rs.getInt("category_id"));
                paper.setCategoryName(rs.getString("category_name"));
                paper.setQuestionNumCount(rs.getInt("question_num_count"));
                paper.setCreateTime(rs.getTimestamp("create_time"));
                list.add(paper);
            }
            return list;
        } finally {
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 添加试卷（返回生成的主键）
     */
    public int add(ExamPaper paper) throws SQLException {
        String sql = "INSERT INTO exam_paper(paper_name, question_count, total_score, time_limit, "
                + "difficulty_level, category_id, create_time, creator, delete_flag) VALUES(?,?,?,?,?,?,?,?,0)";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstat.setString(1, paper.getPaperName());
            pstat.setInt(2, paper.getQuestionCount());
            pstat.setInt(3, paper.getTotalScore());
            pstat.setInt(4, paper.getTimeLimit());
            if (paper.getDifficultyLevel() != null && !paper.getDifficultyLevel().isEmpty()) {
                pstat.setString(5, paper.getDifficultyLevel());
            } else {
                pstat.setNull(5, java.sql.Types.VARCHAR);
            }
            if (paper.getCategoryId() != null && paper.getCategoryId() > 0) {
                pstat.setInt(6, paper.getCategoryId());
            } else {
                pstat.setNull(6, java.sql.Types.INTEGER);
            }
            pstat.setDate(7, new java.sql.Date(System.currentTimeMillis()));
            if (paper.getCreator() != null) {
                pstat.setInt(8, paper.getCreator());
            } else {
                pstat.setNull(8, java.sql.Types.INTEGER);
            }
            int rows = pstat.executeUpdate();
            // 获取生成的主键
            if (rows > 0) {
                ResultSet keys = pstat.getGeneratedKeys();
                if (keys.next()) {
                    paper.setId(keys.getInt(1));
                }
            }
            return rows;
        } finally {
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 逻辑删除试卷
     */
    public int delete(int id) throws SQLException {
        String sql = "UPDATE exam_paper SET delete_flag = 1 WHERE id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, id);
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 修改试卷
     */
    public int update(ExamPaper paper) throws SQLException {
        String sql = "UPDATE exam_paper SET paper_name=?, question_count=?, total_score=?, time_limit=?, "
                + "difficulty_level=?, category_id=?, operate_time=now() WHERE id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setString(1, paper.getPaperName());
            pstat.setInt(2, paper.getQuestionCount());
            pstat.setInt(3, paper.getTotalScore());
            pstat.setInt(4, paper.getTimeLimit());
            if (paper.getDifficultyLevel() != null && !paper.getDifficultyLevel().isEmpty()) {
                pstat.setString(5, paper.getDifficultyLevel());
            } else {
                pstat.setNull(5, java.sql.Types.VARCHAR);
            }
            if (paper.getCategoryId() != null && paper.getCategoryId() > 0) {
                pstat.setInt(6, paper.getCategoryId());
            } else {
                pstat.setNull(6, java.sql.Types.INTEGER);
            }
            pstat.setInt(7, paper.getId());
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }
}
