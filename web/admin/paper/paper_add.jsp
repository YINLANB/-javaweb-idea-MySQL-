<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
<title>添加试题</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all">
</head>
<body>
	<div class="x-body">
		<form action="paperinfo.do" method="post">
			<!-- hidden 页面看不见，可以传数据 -->
			<input type="hidden" name="action" value="add" />
			<div class="layui-form-item">
				<label class="layui-form-label"> <span class="x-red">*</span>题号
				</label>
				<div class="layui-input-inline">
					<input type="text" id="L_pass" name="question_num"
						class="layui-input">
				</div>
				<div class="layui-form-mid layui-word-aux">6到16个字符</div>
			</div>
			<div class="layui-form-item">
				<label for="L_email" class="layui-form-label"> <span
					class="x-red">*</span>题目
				</label>
				<div class="layui-input-inline">
					<input type="text" name="question_content" class="layui-input">
				</div>
				<div class="layui-form-mid layui-word-aux">
					<span class="x-red">*</span>必填
				</div>
			</div>
			<div class="layui-form-item">
				<label for="L_repass" class="layui-form-label"> <span
					class="x-red">*</span>答案
				</label>
				<div class="layui-input-inline">
					<select name="question_answer" style="width: 80px">
						<option value="A">A</option>
						<option value="B">B</option>
						<option value="C">C</option>
						<option value="D">D</option>
					</select>
				</div>
			</div>
			<div class="layui-form-item">
				<label for="L_username" class="layui-form-label"> <span
					class="x-red">*</span>分数
				</label>
				<div class="layui-input-inline">
					<input type="text" id="username" name="question_score"
						class="layui-input">
				</div>
			</div>
			<div class="layui-form-item">
				<label for="L_time" class="layui-form-label"> <span
					class="x-red">*</span>考试时长
				</label>
				<div class="layui-input-inline">
					<input type="text" id="L_time" name="time_limit"
						class="layui-input" value="90">
				</div>
				<div class="layui-form-mid layui-word-aux">单位：分钟</div>
			</div>
			<div class="layui-form-item">
				<label class="layui-form-label">题目分类</label>
				<div class="layui-input-inline">
					<select name="category_id">
						<option value="">请选择分类</option>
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
				<label class="layui-form-label">难度</label>
				<div class="layui-input-inline">
					<select name="difficulty">
						<option value="">请选择难度</option>
						<option value="1">简单</option>
						<option value="2">中等</option>
						<option value="3">困难</option>
					</select>
				</div>
			</div>

			<div class="layui-form-item">
				<label for="L_repass" class="layui-form-label"> </label>
				<button class="layui-btn">添加</button>
			</div>

		</form>

	</div>
	<script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8">
		
	</script>
	<script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8">
		
	</script>
</body>

</html>
