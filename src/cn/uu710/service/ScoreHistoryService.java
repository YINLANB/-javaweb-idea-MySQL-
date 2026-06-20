package cn.uu710.service;

import cn.uu710.dao.ScoreHistoryDao;
import cn.uu710.domain.ScoreHistory;
import cn.uu710.util.ConnUtil;

import java.util.List;

/**
 * 成绩历史记录 Service
 */
public class ScoreHistoryService {

    private ScoreHistoryDao dao = new ScoreHistoryDao();

    /**
     * 查询某学生的所有成绩记录
     */
    public List<ScoreHistory> findByStudentNum(int studentNum) {
        try {
            return dao.findByStudentNum(studentNum);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 添加成绩记录
     */
    public int add(ScoreHistory scoreHistory) {
        try {
            return dao.add(scoreHistory);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 获取某学生的记录数量
     */
    public int getRecordCount(int studentNum) {
        try {
            return dao.getRecordCount(studentNum);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return 0;
    }

    /**
     * 获取成绩趋势数据（用于图表）
     */
    public List<ScoreHistory> getScoreTrend(int studentNum) {
        try {
            return dao.getScoreTrend(studentNum);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }
}
