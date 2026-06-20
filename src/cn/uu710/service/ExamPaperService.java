package cn.uu710.service;

import cn.uu710.dao.ExamPaperDao;
import cn.uu710.dao.ExamPaperQuestionDao;
import cn.uu710.dao.PaperInfoDao;
import cn.uu710.domain.ExamPaper;
import cn.uu710.domain.ExamPaperQuestion;
import cn.uu710.domain.PaperInfo;
import cn.uu710.util.ConnUtil;
import cn.uu710.vo.PageVO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 试卷 Service
 */
public class ExamPaperService {

    private ExamPaperDao examPaperDao = new ExamPaperDao();
    private ExamPaperQuestionDao examPaperQuestionDao = new ExamPaperQuestionDao();
    private PaperInfoDao paperInfoDao = new PaperInfoDao();

    /**
     * 分页查询试卷列表
     */
    public PageVO<ExamPaper> search(int page, int recordOfPage) {
        try {
            PageVO<ExamPaper> pageVO = new PageVO<>();
            int recordCount = examPaperDao.getRecordCount();
            int pageCount = ((recordCount - 1) / recordOfPage) + 1;
            if (page < 1) { page = 1; }
            if (page > pageCount) { page = pageCount; }

            List<ExamPaper> list = examPaperDao.search(page, recordOfPage);
            pageVO.setPageCount(pageCount);
            pageVO.setRecordCount(recordCount);
            pageVO.setPage(page);
            pageVO.setRecordOfPage(recordOfPage);
            pageVO.setList(list);
            return pageVO;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 根据ID获取试卷
     */
    public ExamPaper getById(Integer id) {
        try {
            return examPaperDao.getById(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 获取所有可用试卷（学生端）
     */
    public List<ExamPaper> findAllAvailable() {
        try {
            return examPaperDao.findAllAvailable();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 添加试卷
     */
    public int add(ExamPaper paper) {
        try {
            return examPaperDao.add(paper);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 逻辑删除试卷
     */
    public int delete(Integer id) {
        try {
            return examPaperDao.delete(id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 修改试卷
     */
    public int update(ExamPaper paper) {
        try {
            return examPaperDao.update(paper);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return -1;
    }

    /**
     * 随机组卷：根据配置的题目数量、难度、分类，从题库随机抽取题目
     * 返回true表示成功，false表示题库题目不足
     */
    public boolean generateRandomPaper(ExamPaper paper) {
        try {
            // 1. 添加试卷记录
            int result = examPaperDao.add(paper);
            if (result <= 0) {
                return false;
            }
            int paperId = paper.getId();

            // 2. 从题库中查询符合条件的题目
            List<PaperInfo> candidates = queryCandidateQuestions(paper.getCategoryId(), paper.getDifficultyLevel());

            if (candidates.size() < paper.getQuestionCount()) {
                // 题目不足，仍然创建试卷但不添加题目
                return false;
            }

            // 3. 随机打乱题目列表，取前N道
            List<PaperInfo> shuffled = new ArrayList<>(candidates);
            Collections.shuffle(shuffled);
            List<PaperInfo> selected = shuffled.subList(0, paper.getQuestionCount());

            // 4. 批量插入试卷-题目关联
            List<ExamPaperQuestion> epqList = new ArrayList<>();
            for (PaperInfo p : selected) {
                ExamPaperQuestion epq = new ExamPaperQuestion();
                epq.setExamPaperId(paperId);
                epq.setQuestionId(p.getId());
                epqList.add(epq);
            }
            examPaperQuestionDao.batchAdd(epqList);

            // 5. 更新试卷总分（根据实际选中的题目计算）
            int totalScore = 0;
            for (PaperInfo p : selected) {
                totalScore += p.getQuestionScore();
            }
            paper.setTotalScore(totalScore);
            examPaperDao.update(paper);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 重新生成随机题目（保留试卷配置，替换题目）
     */
    public boolean regeneratePaper(Integer paperId) {
        try {
            ExamPaper paper = examPaperDao.getById(paperId);
            if (paper == null) {
                return false;
            }

            // 1. 删除原有题目关联
            examPaperQuestionDao.deleteByPaperId(paperId);

            // 2. 重新随机抽取题目
            List<PaperInfo> candidates = queryCandidateQuestions(paper.getCategoryId(), paper.getDifficultyLevel());

            if (candidates.size() < paper.getQuestionCount()) {
                return false;
            }

            List<PaperInfo> shuffled = new ArrayList<>(candidates);
            Collections.shuffle(shuffled);
            List<PaperInfo> selected = shuffled.subList(0, paper.getQuestionCount());

            // 3. 批量插入新的题目关联
            List<ExamPaperQuestion> epqList = new ArrayList<>();
            for (PaperInfo p : selected) {
                ExamPaperQuestion epq = new ExamPaperQuestion();
                epq.setExamPaperId(paperId);
                epq.setQuestionId(p.getId());
                epqList.add(epq);
            }
            examPaperQuestionDao.batchAdd(epqList);

            // 4. 更新总分
            int totalScore = 0;
            for (PaperInfo p : selected) {
                totalScore += p.getQuestionScore();
            }
            paper.setTotalScore(totalScore);
            examPaperDao.update(paper);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 获取试卷中的题目ID列表
     */
    public List<Integer> getQuestionIdsByPaperId(Integer paperId) {
        try {
            return examPaperQuestionDao.getQuestionIdsByPaperId(paperId);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 根据试卷ID获取关联的题目对象列表（含选项）
     */
    public List<PaperInfo> getQuestionsByPaperId(Integer paperId) {
        try {
            List<Integer> questionIds = examPaperQuestionDao.getQuestionIdsByPaperId(paperId);
            List<PaperInfo> questionList = new ArrayList<>();
            for (Integer questionId : questionIds) {
                PaperInfo paperInfo = paperInfoDao.getById(questionId);
                if (paperInfo != null) {
                    questionList.add(paperInfo);
                }
            }
            return questionList;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return null;
    }

    /**
     * 根据分类和难度查询可用题目
     */
    private List<PaperInfo> queryCandidateQuestions(Integer categoryId, String difficultyLevel) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT p.*, c.category_name FROM paper_info p "
                + "LEFT JOIN question_category c ON p.category_id = c.id WHERE 1=1");

        List<Object> params = new ArrayList<>();

        if (categoryId != null && categoryId > 0) {
            sql.append(" AND p.category_id = ?");
            params.add(categoryId);
        }

        if (difficultyLevel != null && !difficultyLevel.isEmpty()) {
            sql.append(" AND p.difficulty = ?");
            params.add(Integer.parseInt(difficultyLevel));
        }

        sql.append(" ORDER BY p.id");

        Connection conn = ConnUtil.getConn();
        PreparedStatement pstat = null;
        ResultSet rs = null;
        try {
            pstat = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                pstat.setObject(i + 1, params.get(i));
            }
            rs = pstat.executeQuery();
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
            if (rs != null) { try { rs.close(); } catch (SQLException e) { e.printStackTrace(); } }
            if (pstat != null) { try { pstat.close(); } catch (SQLException e) { e.printStackTrace(); } }
        }
    }

    /**
     * 获取指定分类和难度下可用题目数量（用于前端提示）
     */
    public int countCandidateQuestions(Integer categoryId, String difficultyLevel) {
        try {
            List<PaperInfo> candidates = queryCandidateQuestions(categoryId, difficultyLevel);
            return candidates.size();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnUtil.closeConn();
        }
        return 0;
    }
}
