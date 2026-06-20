package cn.uu710.domain;

/**
 * 试卷配置实体类
 */
public class ExamPaper extends BaseDomainInfo {

    /** 试卷名称 */
    private String paperName;

    /** 题目数量 */
    private Integer questionCount;

    /** 总分 */
    private Integer totalScore;

    /** 考试时长（分钟） */
    private Integer timeLimit;

    /** 难度等级: easy/medium/hard */
    private String difficultyLevel;

    /** 题目分类ID */
    private Integer categoryId;

    /** 分类名称（辅助字段） */
    private String categoryName;

    /** 难度中文名称（辅助字段） */
    private String difficultyName;

    /** 试卷包含的题目列表（辅助字段） */
    private Integer questionNumCount;

    public String getPaperName() {
        return paperName;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public Integer getQuestionCount() {
        return questionCount;
    }

    public void setQuestionCount(Integer questionCount) {
        this.questionCount = questionCount;
    }

    public Integer getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Integer totalScore) {
        this.totalScore = totalScore;
    }

    public Integer getTimeLimit() {
        return timeLimit;
    }

    public void setTimeLimit(Integer timeLimit) {
        this.timeLimit = timeLimit;
    }

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getDifficultyName() {
        return difficultyName;
    }

    public void setDifficultyName(String difficultyName) {
        this.difficultyName = difficultyName;
    }

    public Integer getQuestionNumCount() {
        return questionNumCount;
    }

    public void setQuestionNumCount(Integer questionNumCount) {
        this.questionNumCount = questionNumCount;
    }
}
