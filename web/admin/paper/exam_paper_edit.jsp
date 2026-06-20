<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
   <meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
   <title>编辑试卷</title>

   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
   <script type="text/javascript">
	function modify() {
		var paper_name = document.getElementById("paper_name").value;
		if (null == paper_name || paper_name == '') {
			alert("请输入试卷名称");
			return;
		}
		var form = document.getElementById("modifyform");
		form.submit();
	}
	</script>
</head>
<body>
   <div class="x-body">
       <form action="exampaperinfo.do" method="post" id="modifyform">
         <input type="hidden" name="action" value="update"/>
		 <input type="hidden" name="id" value="${exam_paper.id}"/>

			<div class="layui-form-item">
				<label class="layui-form-label">
					<span class="x-red">*</span>试卷名称
				</label>
				<div class="layui-input-inline">
					<input type="text" id="paper_name" name="paper_name" value="${exam_paper.paperName}" class="layui-input">
				</div>
			</div>

			<div class="layui-form-item">
				<label class="layui-form-label">题目数量</label>
				<div class="layui-input-inline">
					<input type="number" name="question_count" value="${exam_paper.questionCount}" class="layui-input" min="1">
				</div>
				<div class="layui-form-mid layui-word-aux">实际题目数取决于随机抽取结果</div>
			</div>

			<div class="layui-form-item">
				<label class="layui-form-label">总分</label>
				<div class="layui-input-inline">
					<input type="number" name="total_score" value="${exam_paper.totalScore}" class="layui-input" min="1">
				</div>
				<div class="layui-form-mid layui-word-aux">系统会根据实际抽题结果自动计算</div>
			</div>

			<div class="layui-form-item">
				<label class="layui-form-label">考试时长</label>
				<div class="layui-input-inline">
					<input type="number" name="time_limit" value="${exam_paper.timeLimit}" class="layui-input" min="1">
				</div>
				<div class="layui-form-mid layui-word-aux">单位：分钟</div>
			</div>

			<div class="layui-form-item">
				<label class="layui-form-label">难度等级</label>
				<div class="layui-input-inline">
					<select name="difficulty_level">
						<option value="">全部难度</option>
						<option value="easy" <c:if test="${exam_paper.difficultyLevel == 'easy'}">selected="selected"</c:if>>简单</option>
						<option value="medium" <c:if test="${exam_paper.difficultyLevel == 'medium'}">selected="selected"</c:if>>中等</option>
						<option value="hard" <c:if test="${exam_paper.difficultyLevel == 'hard'}">selected="selected"</c:if>>困难</option>
					</select>
				</div>
			</div>

			<div class="layui-form-item">
				<label class="layui-form-label">题目分类</label>
				<div class="layui-input-inline">
					<select name="category_id">
						<option value="">全部分类</option>
						<c:forEach items="${category_list}" var="cat">
							<c:if test="${cat.parentId == 0}">
								<optgroup label="${cat.categoryName}">
									<option value="${cat.id}"
										<c:if test="${exam_paper.categoryId == cat.id}">selected="selected"</c:if>
									>${cat.categoryName}（全部）</option>
									<c:forEach items="${category_list}" var="sub">
										<c:if test="${sub.parentId == cat.id}">
											<option value="${sub.id}"
												<c:if test="${exam_paper.categoryId == sub.id}">selected="selected"</c:if>
											>&nbsp;&nbsp;&nbsp;&nbsp;${sub.categoryName}</option>
										</c:if>
									</c:forEach>
								</optgroup>
							</c:if>
						</c:forEach>
					</select>
				</div>
			</div>

			<div class="layui-form-item">
				<label for="L_sign" class="layui-form-label"></label>
				<button class="layui-btn" key="set-mine" onclick="javascript:modify()">提交修改</button>
			</div>
       </form>
   </div>
   <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
   <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
   <script>
       layui.use(['form','layer'], function(){
           $ = layui.jquery;
           var form = layui.form()
           ,layer = layui.layer;
       });
   </script>
</body>
</html>
