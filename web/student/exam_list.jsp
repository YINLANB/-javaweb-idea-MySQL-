<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="content-type" content="text/html;charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>选择试卷 - 在线答题平台</title>
	<link rel="shortcut icon" href="http://www.uu710.cn/PC-images/佑佑学习网_站标.ico" type="image/x-icon"/>
<link href="main.css" rel="stylesheet" type="text/css" />
<link href="iconfont.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/css/responsive.css" rel="stylesheet" type="text/css" />
<style>
	.exam-list-container {
		max-width: 900px;
		margin: 30px auto;
		padding: 0 20px;
	}
	.page-title {
		text-align: center;
		margin-bottom: 30px;
	}
	.page-title h1 {
		font-size: 24px;
		color: #333;
	}
	.page-title p {
		color: #999;
		margin-top: 8px;
	}
	.exam-card {
		background: #fff;
		border: 1px solid #e8e8e8;
		border-radius: 8px;
		padding: 20px 25px;
		margin-bottom: 15px;
		transition: box-shadow 0.3s;
	}
	.exam-card:hover {
		box-shadow: 0 2px 12px rgba(0,0,0,0.1);
	}
	.exam-card-title {
		font-size: 18px;
		color: #333;
		font-weight: bold;
		margin-bottom: 10px;
	}
	.exam-card-info {
		color: #666;
		font-size: 14px;
		line-height: 1.8;
	}
	.exam-card-info span {
		margin-right: 20px;
	}
	.exam-card-info .label {
		color: #999;
	}
	.btn-exam {
		display: inline-block;
		padding: 8px 25px;
		background: #1E9FFF;
		color: #fff;
		border: none;
		border-radius: 4px;
		cursor: pointer;
		font-size: 14px;
		text-decoration: none;
		margin-top: 12px;
	}
	.btn-exam:hover {
		background: #0C7CD5;
	}
	.difficulty-easy {
		color: #009688;
		font-weight: bold;
	}
	.difficulty-medium {
		color: #FFB800;
		font-weight: bold;
	}
	.difficulty-hard {
		color: #FF5722;
		font-weight: bold;
	}
	.no-paper {
		text-align: center;
		padding: 50px 0;
		color: #999;
		font-size: 16px;
	}
	.tag {
		display: inline-block;
		padding: 2px 8px;
		border-radius: 3px;
		font-size: 12px;
		color: #fff;
		margin-right: 5px;
	}
</style>
<script type="text/javascript">
<c:if test="${not empty tip_info}">
	alert('${tip_info}');
	window.close();
</c:if>
</script>
</head>
<body>
	<div class="main">
		<div class="exam-list-container">
			<div class="page-title">
				<h1>选择试卷</h1>
				<p>请选择一份试卷开始答题</p>
			</div>

			<c:choose>
				<c:when test="${empty exam_paper_list}">
					<div class="no-paper">
						<i class="icon iconfont" style="font-size:48px;">&#xe6fb;</i>
						<p style="margin-top:15px;">暂无可用试卷</p>
						<p style="font-size:13px;">请联系管理员创建试卷</p>
					</div>
				</c:when>
				<c:otherwise>
					<c:forEach items="${exam_paper_list}" var="paper">
						<div class="exam-card">
							<div class="exam-card-title">
								<i class="icon iconfont">&#xe6fb;</i>
								${paper.paperName}
							</div>
							<div class="exam-card-info">
								<span><span class="label">题目数量：</span>${paper.questionCount}题</span>
								<span><span class="label">总分：</span>${paper.totalScore}分</span>
								<span><span class="label">考试时长：</span>${paper.timeLimit}分钟</span>
							</div>
							<div class="exam-card-info">
								<span>
									<span class="label">难度：</span>
									<c:choose>
										<c:when test="${paper.difficultyLevel == 'easy'}">
											<span class="difficulty-easy">简单</span>
										</c:when>
										<c:when test="${paper.difficultyLevel == 'medium'}">
											<span class="difficulty-medium">中等</span>
										</c:when>
										<c:when test="${paper.difficultyLevel == 'hard'}">
											<span class="difficulty-hard">困难</span>
										</c:when>
										<c:otherwise>
											<span>不限</span>
										</c:otherwise>
									</c:choose>
								</span>
								<span><span class="label">分类：</span>${paper.categoryName != null ? paper.categoryName : '不限'}</span>
							</div>
							<a class="btn-exam" href="${pageContext.request.contextPath}/student/exam.do?action=start&paper_id=${paper.id}"
								onclick="return confirm('确定要开始考试吗？开始后将计时。');">
								开始考试
							</a>
						</div>
					</c:forEach>
				</c:otherwise>
			</c:choose>
		</div>
	</div>
</body>
</html>
