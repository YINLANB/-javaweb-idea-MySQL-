package cn.uu710.service;

import cn.uu710.dao.OptionInfoDao;
import cn.uu710.dao.WrongQuestionDao;
import cn.uu710.domain.OptionInfo;
import cn.uu710.domain.WrongQuestion;
import cn.uu710.util.ConnUtil;

import java.util.List;

public class WrongQuestionService {

    private WrongQuestionDao dao = new WrongQuestionDao();
    private OptionInfoDao optionInfoDao = new OptionInfoDao();

    /**
     * 查询某学生的所有错题（带选项信息）
     */
    public List<WrongQuestion> findByStudentNum(int studentNum) {
        try {
            List<WrongQuestion> list = dao.findByStudentNum(studentNum);
            // 为每道错题加载选项信息
            for (WrongQuestion wq : list) {
                List<OptionInfo> optionList = optionInfoDao.getByQuestionNum(wq.getQuestionNumId());
                wq.setOptionList(optionList);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 添加错题
     */
    public int add(WrongQuestion wrongQuestion) {
        try {
            return dao.add(wrongQuestion);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 逻辑删除错题
     */
    public int delete(int id) {
        try {
            return dao.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 更新错题记录
     */
    public int update(WrongQuestion wrongQuestion) {
        try {
            return dao.update(wrongQuestion);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 检查是否已存在
     */
    public boolean exist(int studentNum, int questionNumId) {
        try {
            return dao.exist(studentNum, questionNumId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return false;
    }

    /**
     * 获取错题数量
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
     * 根据ID获取错题记录（含选项）
     */
    public WrongQuestion getById(int id) {
        try {
            WrongQuestion wq = dao.getById(id);
            if (wq != null) {
                List<OptionInfo> optionList = optionInfoDao.getByQuestionNum(wq.getQuestionNumId());
                wq.setOptionList(optionList);
            }
            return wq;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }
}
