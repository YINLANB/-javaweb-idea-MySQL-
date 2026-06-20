package cn.uu710.domain;

import java.util.List;

/**
 * 试卷信息实体类
 */
public class PaperInfo extends BaseDomainInfo {

	private Integer questionNum;
	private String questionContent;
	private Integer questionScore;
	private String questionAnswer;
	private Integer timeLimit;
	private Integer categoryId;
	private Integer difficulty;
	// 辅助信息，数据库中没有该字段
	private OptionInfo optionInfo;
	private List<OptionInfo> optionList;
	// 辅助字段：分类名称
	private String categoryName;

	public Integer getQuestionNum() {
		return questionNum;
	}

	public void setQuestionNum(Integer questionNum) {
		this.questionNum = questionNum;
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

	public String getQuestionAnswer() {
		return questionAnswer;
	}

	public void setQuestionAnswer(String questionAnswer) {
		this.questionAnswer = questionAnswer;
	}

	public Integer getTimeLimit() {
		return timeLimit;
	}

	public void setTimeLimit(Integer timeLimit) {
		this.timeLimit = timeLimit;
	}

	public OptionInfo getOptionInfo() {
		return optionInfo;
	}

	public void setOptionInfo(OptionInfo optionInfo) {
		this.optionInfo = optionInfo;
	}

	public List<OptionInfo> getOptionList() {
		return optionList;
	}

	public void setOptionList(List<OptionInfo> optionList) {
		this.optionList = optionList;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public Integer getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(Integer difficulty) {
		this.difficulty = difficulty;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
}
