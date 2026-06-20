package cn.uu710.service;

import cn.uu710.dao.QuestionCategoryDao;
import cn.uu710.domain.QuestionCategory;
import cn.uu710.util.ConnUtil;

import java.sql.SQLException;
import java.util.List;

/**
 * 题目分类 Service
 */
public class QuestionCategoryService {

    private QuestionCategoryDao dao = new QuestionCategoryDao();

    public List<QuestionCategory> findAll() {
        try {
            return dao.findAll();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    public QuestionCategory getById(Integer id) {
        try {
            return dao.getById(id);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    public int add(QuestionCategory category) {
        try {
            return dao.add(category);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    public int update(QuestionCategory category) {
        try {
            return dao.update(category);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    public int delete(Integer id) {
        try {
            return dao.delete(id);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    public int getRecordCount() {
        try {
            return dao.getRecordCount();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return 0;
    }
}
