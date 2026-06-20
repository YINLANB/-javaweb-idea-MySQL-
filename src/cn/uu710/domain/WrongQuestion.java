package cn.uu710.domain;

import java.util.List;

/**
 * 错题本实体类
 */
public class WrongQuestion extends BaseDomainInfo {

    // 学号
    private Integer studentNum;
    // 题目ID
    private Integer questionNumId;
    // 学生答案
    private String studentAnswer;
    // 正确答案
    private String correctAnswer;

    // 辅助字段：用于显示题目详情（数据库中不存储）
    private String questionContent;
    private Integer questionScore;
    private List<OptionInfo> optionList;

    public Integer getStudentNum() {
        return studentNum;
    }

    public void setStudentNum(Integer studentNum) {
        this.studentNum = studentNum;
    }

    public Integer getQuestionNumId() {
        return questionNumId;
    }

    public void setQuestionNumId(Integer questionNumId) {
        this.questionNumId = questionNumId;
    }

    public String getStudentAnswer() {
        return studentAnswer;
    }

    public void setStudentAnswer(String studentAnswer) {
        this.studentAnswer = studentAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }

    public Integer getQuestionScore() {
        return questionScore;
    }

    public void setQuestionScore(Integer questionScore) {
        this.questionScore = questionScore;
    }

    public List<OptionInfo> getOptionList() {
        return optionList;
    }

    public void setOptionList(List<OptionInfo> optionList) {
        this.optionList = optionList;
    }
}
