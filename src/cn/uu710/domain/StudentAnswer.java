package cn.uu710.domain;

import java.util.Date;

/**
 *学生答案信息实体类
 */
public class StudentAnswer extends BaseDomainInfo {

	private Integer studentNumId;
	private Integer questionNumId;
	private String answerType;
	private Integer studentScore;
	private Date startTime;
	private Date submitTime;
	// 防作弊字段
	private Integer switchCount;  // 切屏次数
	private Integer cheatFlag;    // 作弊标记: 0正常 1疑似作弊
	// 辅助信息
	private StudentInfo studentInfo;
	private PaperInfo paperInfo;
	private AcademyInfo academyInfo;

	public Integer getStudentScore() {
		return studentScore;
	}

	public void setStudentScore(Integer studentScore) {
		this.studentScore = studentScore;
	}

	public Date getStartTime() {
		return startTime;
	}

	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}

	public Date getSubmitTime() {
		return submitTime;
	}

	public void setSubmitTime(Date submitTime) {
		this.submitTime = submitTime;
	}

	public String getAnswerType() {
		return answerType;
	}

	public void setAnswerType(String answerType) {
		this.answerType = answerType;
	}

	public Integer getStudentNumId() {
		return studentNumId;
	}

	public void setStudentNumId(Integer studentNumId) {
		this.studentNumId = studentNumId;
	}

	public Integer getQuestionNumId() {
		return questionNumId;
	}

	public void setQuestionNumId(Integer questionNumId) {
		this.questionNumId = questionNumId;
	}

	public StudentInfo getStudentInfo() {
		return studentInfo;
	}

	public void setStudentInfo(StudentInfo studentInfo) {
		this.studentInfo = studentInfo;
	}

	public PaperInfo getPaperInfo() {
		return paperInfo;
	}

	public void setPaperInfo(PaperInfo paperInfo) {
		this.paperInfo = paperInfo;
	}

	public AcademyInfo getAcademyInfo() {
		return academyInfo;
	}

	public void setAcademyInfo(AcademyInfo academyInfo) {
		this.academyInfo = academyInfo;
	}

	public Integer getSwitchCount() {
		return switchCount;
	}

	public void setSwitchCount(Integer switchCount) {
		this.switchCount = switchCount;
	}

	public Integer getCheatFlag() {
		return cheatFlag;
	}

	public void setCheatFlag(Integer cheatFlag) {
		this.cheatFlag = cheatFlag;
	}

}
