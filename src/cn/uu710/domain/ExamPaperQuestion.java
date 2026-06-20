package cn.uu710.domain;

/**
 * 试卷-题目关联实体类
 */
public class ExamPaperQuestion {

    /** 主键 */
    private Integer id;

    /** 试卷ID */
    private Integer examPaperId;

    /** 题目ID（关联paper_info.id） */
    private Integer questionId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getExamPaperId() {
        return examPaperId;
    }

    public void setExamPaperId(Integer examPaperId) {
        this.examPaperId = examPaperId;
    }

    public Integer getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Integer questionId) {
        this.questionId = questionId;
    }
}
