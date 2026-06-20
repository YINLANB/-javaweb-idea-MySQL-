package cn.uu710.dao;

import cn.uu710.domain.QuestionCategory;
import cn.uu710.util.ConnUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 题目分类 DAO
 */
public class QuestionCategoryDao {

    /**
     * 查询所有分类
     */
    public List<QuestionCategory> findAll() throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT * FROM question_category WHERE delete_flag=1 ORDER BY sort_order ASC, id ASC";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            List<QuestionCategory> list = new ArrayList<>();
            while (rs.next()) {
                QuestionCategory category = new QuestionCategory();
                category.setId(rs.getInt("id"));
                category.setCategoryName(rs.getString("category_name"));
                category.setParentId(rs.getInt("parent_id"));
                category.setSortOrder(rs.getInt("sort_order"));
                category.setCreateTime(rs.getTimestamp("create_time"));
                category.setCreator(rs.getInt("creator"));
                category.setOperateTime(rs.getTimestamp("operate_time"));
                category.setOperator(rs.getInt("operator"));
                category.setDeleteFlag(rs.getInt("delete_flag"));
                list.add(category);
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
     * 根据ID获取分类
     */
    public QuestionCategory getById(Integer id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT * FROM question_category WHERE id=?";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            if (rs.next()) {
                QuestionCategory category = new QuestionCategory();
                category.setId(rs.getInt("id"));
                category.setCategoryName(rs.getString("category_name"));
                category.setParentId(rs.getInt("parent_id"));
                category.setSortOrder(rs.getInt("sort_order"));
                category.setCreateTime(rs.getTimestamp("create_time"));
                category.setCreator(rs.getInt("creator"));
                category.setOperateTime(rs.getTimestamp("operate_time"));
                category.setOperator(rs.getInt("operator"));
                category.setDeleteFlag(rs.getInt("delete_flag"));
                return category;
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

    /**
     * 添加分类
     */
    public int add(QuestionCategory category) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "INSERT INTO question_category(category_name, parent_id, sort_order, create_time, delete_flag) VALUES(?, ?, ?, NOW(), 1)";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, category.getCategoryName());
            stmt.setInt(2, category.getParentId() != null ? category.getParentId() : 0);
            stmt.setInt(3, category.getSortOrder() != null ? category.getSortOrder() : 0);
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 修改分类
     */
    public int update(QuestionCategory category) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "UPDATE question_category SET category_name=?, parent_id=?, sort_order=?, operate_time=now() WHERE id=?";
        PreparedStatement stmt = null;
        try {
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, category.getCategoryName());
            stmt.setInt(2, category.getParentId() != null ? category.getParentId() : 0);
            stmt.setInt(3, category.getSortOrder() != null ? category.getSortOrder() : 0);
            stmt.setInt(4, category.getId());
            return stmt.executeUpdate();
        } finally {
            if (stmt != null) {
                try { stmt.close(); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    /**
     * 删除分类（逻辑删除）
     */
    public int delete(Integer id) throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "UPDATE question_category SET delete_flag=0 WHERE id=?";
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
     * 获取记录总数
     */
    public int getRecordCount() throws SQLException {
        Connection conn = ConnUtil.getConn();
        String sql = "SELECT COUNT(*) AS recordCount FROM question_category WHERE delete_flag=1";
        PreparedStatement stmt = null;
        ResultSet rs = null;
        try {
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            rs.next();
            return rs.getInt("recordCount");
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
