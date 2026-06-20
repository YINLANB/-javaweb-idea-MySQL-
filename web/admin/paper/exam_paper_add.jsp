<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
<title>创建试卷（随机组卷）</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all">
<style>
.tip-box {
	background: #f2f2f2;
	border-left: 3px solid #1E9FFF;
	padding: 10px 15px;
	margin: 10px 0;
	font-size: 13px;
	color: #666;
}
.tip-box b {
	color: #FF5722;
}
.generate-section {
	margin-top: 15px;
	padding: 15px;
	background: #f9f9f9;
	border: 1px dashed #ddd;
	border-radius: 5px;
}
.generate-section h3 {
	margin: 0 0 10px 0;
	font-size: 14px;
	color: #333;
}
</style>
</head>
<body>
	<div class="x-body">
		<div class="tip-box">
			<b>提示：</b>填写试卷配置信息后，点击"随机组卷"按钮将从题库中根据分类和难度自动随机抽取题目。请确保题库中有足够数量的题目。
		</div>
		<form action="exampaperinfo.do" method="post" id="addForm">
			<input type="hidden" name="action" value="generate" />

			<div class="generate-section">
				<h3>试卷基本信息</h3>

				<div class="layui-form-item">
					<label class="layui-form-label">
						<span class="x-red">*</span>试卷名称
					</label>
					<div class="layui-input-inline">
						<input type="text" name="paper_name" class="layui-input" placeholder="例如：Java基础测试" required>
					</div>
				</div>

				<div class="layui-form-item">
					<label class="layui-form-label">
						<span class="x-red">*</span>题目数量
					</label>
					<div class="layui-input-inline">
						<input type="number" name="question_count" class="layui-input" value="10" min="1" required>
					</div>
					<div class="layui-form-mid layui-word-aux">从题库中随机抽取的题目数</div>
				</div>

				<div class="layui-form-item">
					<label class="layui-form-label">
						<span class="x-red">*</span>考试时长
					</label>
					<div class="layui-input-inline">
						<input type="number" name="time_limit" class="layui-input" value="90" min="1" required>
					</div>
					<div class="layui-form-mid layui-word-aux">单位：分钟</div>
				</div>

				<div class="layui-form-item">
					<label class="layui-form-label">总分</label>
					<div class="layui-input-inline">
						<input type="number" name="total_score" class="layui-input" value="100" min="1">
					</div>
					<div class="layui-form-mid layui-word-aux">系统会根据实际抽题结果自动计算，此处为初始值</div>
				</div>
			</div>

			<div class="generate-section" style="margin-top:10px;">
				<h3>抽题条件（可选，不选则从全部题目中随机抽取）</h3>

				<div class="layui-form-item">
					<label class="layui-form-label">题目分类</label>
					<div class="layui-input-inline">
						<select name="category_id" id="categorySelect" onchange="updateCount()">
							<option value="">全部分类</option>
							<c:forEach items="${category_list}" var="cat">
								<c:if test="${cat.parentId == 0}">
									<optgroup label="${cat.categoryName}">
										<option value="${cat.id}">${cat.categoryName}（全部）</option>
										<c:forEach items="${category_list}" var="sub">
											<c:if test="${sub.parentId == cat.id}">
												<option value="${sub.id}">&nbsp;&nbsp;&nbsp;&nbsp;${sub.categoryName}</option>
											</c:if>
										</c:forEach>
									</optgroup>
								</c:if>
							</c:forEach>
						</select>
					</div>
				</div>

				<div class="layui-form-item">
					<label class="layui-form-label">难度等级</label>
					<div class="layui-input-inline">
						<select name="difficulty_level" id="difficultySelect" onchange="updateCount()">
							<option value="">全部难度</option>
							<option value="easy">简单</option>
							<option value="medium">中等</option>
							<option value="hard">困难</option>
						</select>
					</div>
				</div>

				<div class="layui-form-item">
					<label class="layui-form-label"></label>
					<div class="layui-input-inline">
						<span id="availableCount" style="color:#009688;font-weight:bold;">正在查询...</span>
					</div>
				</div>
			</div>

			<div class="layui-form-item">
				<label for="L_repass" class="layui-form-label"></label>
				<button class="layui-btn" type="button" onclick="doGenerate()">
					<i class="layui-icon">&#xe609;</i> 随机组卷
				</button>
				<button class="layui-btn layui-btn-normal" type="button" onclick="doSaveOnly()">
					仅保存配置
				</button>
			</div>
		</form>
	</div>
	<script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
	<script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
	<script>
		function updateCount() {
			var categoryId = document.getElementById('categorySelect').value;
			var difficulty = document.getElementById('difficultySelect').value;
			var countSpan = document.getElementById('availableCount');
			countSpan.innerHTML = '正在查询...';
			countSpan.style.color = '#999';

			var url = 'exampaperinfo.do?action=count_questions';
			if (categoryId) { url += '&category_id=' + categoryId; }
			if (difficulty) { url += '&difficulty=' + difficulty; }

			var xhr = new XMLHttpRequest();
			xhr.open('GET', url, true);
			xhr.onreadystatechange = function() {
				if (xhr.readyState == 4 && xhr.status == 200) {
					var count = parseInt(xhr.responseText);
					countSpan.innerHTML = '当前条件下可用题目数：<b>' + count + '</b> 道';
					if (count > 0) {
						countSpan.style.color = '#009688';
					} else {
						countSpan.style.color = '#FF5722';
					}
				}
			};
			xhr.send();
		}

		function doGenerate() {
			var form = document.getElementById('addForm');
			var questionCount = form.querySelector('[name="question_count"]').value;
			var available = document.getElementById('availableCount').innerHTML;
			var countMatch = available.match(/(\d+)/);
			var availableCount = countMatch ? parseInt(countMatch[1]) : 0;

			if (parseInt(questionCount) > availableCount) {
				alert('您请求的题目数量（' + questionCount + '）超过可用题目数（' + availableCount + '），请调整！');
				return;
			}
			if (!confirm('确定要随机组卷吗？系统将自动从题库中抽取题目。')) {
				return;
			}
			form.action = 'exampaperinfo.do';
			form.submit();
		}

		function doSaveOnly() {
			var form = document.getElementById('addForm');
			form.querySelector('[name="action"]').value = 'add';
			if (!confirm('仅保存试卷配置，不抽取题目。')) {
				return;
			}
			form.submit();
		}

		// 页面加载时查询可用题目数
		window.onload = updateCount;
	</script>
</body>
</html>
