package cn.uu710.domain;

import java.util.List;

/**
 * 讨论区评论实体类
 */
public class Discussion extends BaseDomainInfo {
    // 题目ID
    private Integer questionNumId;
    // 学号
    private Integer studentNum;
    // 学生名称
    private String studentName;
    // 讨论内容
    private String content;
    // 父评论ID，0表示顶级评论
    private Integer parentId;

    // 辅助字段：题目内容（数据库中不存储，查询时关联获取）
    private String questionContent;
    // 辅助字段：回复列表（数据库中不存储）
    private List<Discussion> replyList;

    public Integer getQuestionNumId() {
        return questionNumId;
    }

    public void setQuestionNumId(Integer questionNumId) {
        this.questionNumId = questionNumId;
    }

    public Integer getStudentNum() {
        return studentNum;
    }

    public void setStudentNum(Integer studentNum) {
        this.studentNum = studentNum;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Integer getParentId() {
        return parentId;
    }

    public void setParentId(Integer parentId) {
        this.parentId = parentId;
    }

    public String getQuestionContent() {
        return questionContent;
    }

    public void setQuestionContent(String questionContent) {
        this.questionContent = questionContent;
    }

    public List<Discussion> getReplyList() {
        return replyList;
    }

    public void setReplyList(List<Discussion> replyList) {
        this.replyList = replyList;
    }
}
