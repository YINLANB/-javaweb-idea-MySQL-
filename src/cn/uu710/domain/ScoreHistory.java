package cn.uu710.domain;

import java.util.Date;

/**
 * 成绩历史记录实体类
 */
public class ScoreHistory extends BaseDomainInfo {

    /** 学号 */
    private Integer studentNum;

    /** 试卷ID */
    private Integer examPaperId;

    /** 得分 */
    private Integer score;

    /** 总分 */
    private Integer totalScore;

    /** 考试时间 */
    private Date examTime;

    /** 考试名称 */
    private String examName;

    public Integer getStudentNum() {
        return studentNum;
    }

    public void setStudentNum(Integer studentNum) {
        this.studentNum = studentNum;
    }

    public Integer getExamPaperId() {
        return examPaperId;
    }

    public void setExamPaperId(Integer examPaperId) {
        this.examPaperId = examPaperId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public Integer getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(Integer totalScore) {
        this.totalScore = totalScore;
    }

    public Date getExamTime() {
        return examTime;
    }

    public void setExamTime(Date examTime) {
        this.examTime = examTime;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }
}
