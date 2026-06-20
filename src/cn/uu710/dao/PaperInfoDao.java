package cn.uu710.dao;

import cn.uu710.domain.PaperInfo;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaperInfoDao {
    /**
     * 分页查询
     *
     * @param page
     * @param recordOfpage
     * @return
     * @throws SQLException
     */
    public List<PaperInfo> search(int page, int recordOfpage)
            throws SQLException {
        List<PaperInfo> paperInfoList = new ArrayList<>();
        String sql = "SELECT p.*, c.category_name FROM paper_info p "
                + "LEFT JOIN question_category c ON p.category_id = c.id "
                + "ORDER BY p.question_num ASC LIMIT ?,?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, (page - 1) * recordOfpage);
            pstat.setInt(2, recordOfpage);
            rs = pstat.executeQuery();
            while (rs.next()) {
                PaperInfo paperInfo = new PaperInfo();
                paperInfo.setId(rs.getInt("id"));
                paperInfo.setQuestionNum(rs.getInt("question_num"));
                paperInfo.setQuestionContent(rs.getString("question_content"));
                paperInfo.setQuestionScore(rs.getInt("question_score"));
                paperInfo.setQuestionAnswer(rs.getString("question_answer"));
                paperInfo.setTimeLimit(rs.getInt("time_limit"));
                paperInfo.setCategoryId(rs.getInt("category_id"));
                paperInfo.setDifficulty(rs.getInt("difficulty"));
                paperInfo.setCategoryName(rs.getString("category_name"));
                paperInfo.setCreateTime(rs.getTimestamp("create_time"));
                paperInfo.setCreator(rs.getInt("creator"));
                paperInfo.setOperateTime(rs.getTimestamp("operate_time"));
                paperInfo.setOperator(rs.getInt("operator"));
                paperInfoList.add(paperInfo);

            }
            return paperInfoList;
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
     * 获取记录总数
     *
     * @return
     * @throws SQLException
     */
    public int getRecordCount() throws SQLException {
        String sql = "select count(*) as recordCount from paper_info";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            rs = pstat.executeQuery();
            rs.next();
            return rs.getInt("recordCount");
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
     * 根据主键获取试卷信息
     *
     * @param id
     * @return
     * @throws SQLException
     */
    public PaperInfo getById(Integer id) throws SQLException {

        String sql = "SELECT p.*, c.category_name FROM paper_info p "
                + "LEFT JOIN question_category c ON p.category_id = c.id "
                + "WHERE p.id=?";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, id);
            rs = pstat.executeQuery();

            if (rs.next()) {
                PaperInfo paperInfo = new PaperInfo();
                paperInfo.setId(rs.getInt("id"));
                paperInfo.setQuestionNum(rs.getInt("question_num"));
                paperInfo.setQuestionContent(rs.getString("question_content"));
                paperInfo.setQuestionScore(rs.getInt("question_score"));
                paperInfo.setQuestionAnswer(rs.getString("question_answer"));
                paperInfo.setTimeLimit(rs.getInt("time_limit"));
                paperInfo.setCategoryId(rs.getInt("category_id"));
                paperInfo.setDifficulty(rs.getInt("difficulty"));
                paperInfo.setCategoryName(rs.getString("category_name"));
                paperInfo.setCreateTime(rs.getDate("create_time"));
                paperInfo.setCreator(rs.getInt("creator"));
                paperInfo.setOperateTime(rs.getTimestamp("operate_time"));
                paperInfo.setOperator(rs.getInt("operator"));
                return paperInfo;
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

    /**
     * 添加
     *
     * @param paperInfo
     * @return
     * @throws SQLException
     */
    public int add(PaperInfo paperInfo) throws SQLException {
        String sql = "INSERT INTO paper_info(question_num,question_content,question_score,question_answer,time_limit,category_id,difficulty,create_time) VALUES(?,?,?,?,?,?,?,now())";
        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);
            pstat.setInt(1, paperInfo.getQuestionNum());
            pstat.setString(2, paperInfo.getQuestionContent());
            pstat.setInt(3, paperInfo.getQuestionScore());
            pstat.setString(4, paperInfo.getQuestionAnswer());
            pstat.setInt(5, paperInfo.getTimeLimit());
            if (paperInfo.getCategoryId() != null && paperInfo.getCategoryId() > 0) {
                pstat.setInt(6, paperInfo.getCategoryId());
            } else {
                pstat.setNull(6, java.sql.Types.INTEGER);
            }
            if (paperInfo.getDifficulty() != null && paperInfo.getDifficulty() > 0) {
                pstat.setInt(7, paperInfo.getDifficulty());
            } else {
                pstat.setNull(7, java.sql.Types.INTEGER);
            }
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 删除
     *
     * @param id
     * @return
     * @throws SQLException
     */
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM paper_info WHERE id=?";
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
     * 修改
     *
     * @param paperInfo
     * @return
     * @throws SQLException
     */
    public int update(PaperInfo paperInfo) throws SQLException {
        String sql = "UPDATE paper_info SET question_num=?,question_content=?,question_score=?,question_answer=?,time_limit=?,category_id=?,difficulty=?,operate_time=now()  where id=?";
        Connection conn = ConnUtil.getConn();

        PreparedStatement pstat = null;
        try {
            pstat = conn.prepareStatement(sql);

            pstat.setInt(1, paperInfo.getQuestionNum());
            pstat.setString(2, paperInfo.getQuestionContent());
            pstat.setInt(3, paperInfo.getQuestionScore());
            pstat.setString(4, paperInfo.getQuestionAnswer());
            pstat.setInt(5, paperInfo.getTimeLimit());
            if (paperInfo.getCategoryId() != null && paperInfo.getCategoryId() > 0) {
                pstat.setInt(6, paperInfo.getCategoryId());
            } else {
                pstat.setNull(6, java.sql.Types.INTEGER);
            }
            if (paperInfo.getDifficulty() != null && paperInfo.getDifficulty() > 0) {
                pstat.setInt(7, paperInfo.getDifficulty());
            } else {
                pstat.setNull(7, java.sql.Types.INTEGER);
            }

            pstat.setInt(8, paperInfo.getId());
            return pstat.executeUpdate();
        } finally {
            if (pstat != null) {
                try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    public List<PaperInfo> findAll() throws SQLException {
        // 1.获取连接
        Connection conn = ConnUtil.getConn();
        // 2. sql
        String sql = "SELECT p.*, c.category_name FROM paper_info p "
                + "LEFT JOIN question_category c ON p.category_id = c.id "
                + "ORDER BY p.question_num";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            // 3 生成预处理语句
            stmt = conn.prepareStatement(sql);

            // 4 发送查询语句
            rs = stmt.executeQuery();
            // 对结果集处理
            List<PaperInfo> list = new ArrayList<>();
            while (rs.next()) {
                PaperInfo paperInfo = new PaperInfo();
                paperInfo.setId(rs.getInt("id"));
                paperInfo.setQuestionNum(rs.getInt("question_num"));
                paperInfo.setQuestionContent(rs.getString("question_content"));
                paperInfo.setQuestionScore(rs.getInt("question_score"));
                paperInfo.setQuestionAnswer(rs.getString("question_answer"));
                paperInfo.setTimeLimit(rs.getInt("time_limit"));
                paperInfo.setCategoryId(rs.getInt("category_id"));
                paperInfo.setDifficulty(rs.getInt("difficulty"));
                paperInfo.setCategoryName(rs.getString("category_name"));
                list.add(paperInfo);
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


    public PaperInfo getByQuestionNumId(Integer questionNumId)
            throws SQLException {

        String sql = "SELECT p.*, c.category_name FROM paper_info p "
                + "LEFT JOIN question_category c ON p.category_id = c.id "
                + "WHERE p.question_num=?";

        Connection conn = ConnUtil.getConn();

        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql);

            pstat.setInt(1, questionNumId);

            rs = pstat.executeQuery();

            if (rs.next()) {
                PaperInfo paperInfo = new PaperInfo();
                paperInfo.setId(rs.getInt("id"));
                paperInfo.setQuestionNum(rs.getInt("question_num"));
                paperInfo.setQuestionContent(rs.getString("question_content"));
                paperInfo.setQuestionScore(rs.getInt("question_score"));
                paperInfo.setQuestionAnswer(rs.getString("question_answer"));
                paperInfo.setTimeLimit(rs.getInt("time_limit"));
                paperInfo.setCategoryId(rs.getInt("category_id"));
                paperInfo.setDifficulty(rs.getInt("difficulty"));
                paperInfo.setCategoryName(rs.getString("category_name"));
                paperInfo.setCreateTime(rs.getDate("create_time"));
                paperInfo.setCreator(rs.getInt("creator"));
                paperInfo.setOperateTime(rs.getTimestamp("operate_time"));
                paperInfo.setOperator(rs.getInt("operator"));
                return paperInfo;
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
