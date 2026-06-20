<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
<title>试卷管理</title>

<link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/pag.css" media="all">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all">
<script type="text/javascript">
	function del(id) {
		if (confirm("您确定要删除该试卷吗？删除后不可恢复！")) {
			var visitPath = "exampaperinfo.do?action=delete&id=" + id;
			location.href = visitPath;
		}
	}
	function regenerate(id) {
		if (confirm("确定要重新生成该试卷的随机题目吗？原有题目将被替换。")) {
			location.href = "exampaperinfo.do?action=regenerate&id=" + id;
		}
	}
</script>
</head>
<body>

	<div class="x-nav">
		<span class="layui-breadcrumb"> <a><cite>首页</cite></a> <a><cite>试卷管理</cite></a>
		</span>
	</div>
	<div class="x-body">
		${tip_info}
		<div class="tools">
			<ul class="toolbar">
				<li onclick="user_management_add('创建试卷','exampaperinfo.do?action=enter_add','650','500')"><span><img src="${pageContext.request.contextPath}/images/t01.png" /></span>创建试卷</li>
			</ul>
		</div>
		<div class="table-wrapper">
		<table class="tablelist">
			<thead>
				<tr>
					<th style="width:30px">ID</th>
					<th>试卷名称</th>
					<th>题目数</th>
					<th>总分</th>
					<th>时长(分)</th>
					<th>难度</th>
					<th>分类</th>
					<th>创建时间</th>
					<th>操作</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach items="${page_vo.list}" var="paper">
					<tr>
						<td class="center">${paper.id}</td>
						<td class="center">${paper.paperName}</td>
						<td class="center">${paper.questionNumCount}/${paper.questionCount}</td>
						<td class="center">${paper.totalScore}</td>
						<td class="center">${paper.timeLimit}</td>
						<td class="center">
							<c:choose>
								<c:when test="${paper.difficultyLevel == 'easy'}">
									<span style="color:#fff;background:#009688;padding:2px 8px;border-radius:3px;">简单</span>
								</c:when>
								<c:when test="${paper.difficultyLevel == 'medium'}">
									<span style="color:#fff;background:#FFB800;padding:2px 8px;border-radius:3px;">中等</span>
								</c:when>
								<c:when test="${paper.difficultyLevel == 'hard'}">
									<span style="color:#fff;background:#FF5722;padding:2px 8px;border-radius:3px;">困难</span>
								</c:when>
								<c:otherwise>
									<span style="color:#999;">未设置</span>
								</c:otherwise>
							</c:choose>
						</td>
						<td class="center">${paper.categoryName != null ? paper.categoryName : '不限'}</td>
						<td class="center">
							<fmt:formatDate value="${paper.createTime}" pattern="yyyy-MM-dd HH:mm"/>
						</td>
						<td class="td-manage">
							<a title="编辑" href="javascript:;"
								onclick="paper_edit('编辑试卷','exampaperinfo.do?action=enter_update&id=${paper.id}','${paper.id}','','550')"
								class="ml-5" style="text-decoration: none">
								<i class="layui-icon">&#xe642;</i>
							</a>
							<a title="重新组卷" href="javascript:;"
								onclick="regenerate('${paper.id}')"
								class="ml-5" style="text-decoration: none;color:#FF9800;">
								<i class="layui-icon">&#xe669;</i>
							</a>
							<a title="删除" href="#" onclick="del('${paper.id}')"
								style="text-decoration: none">
								<i class="layui-icon">&#xe640;</i>
							</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		</div>
		<div class="turnPage center fr">
			<span style="margin-right: 20px;">共${page_vo.recordCount}条记录,当前第${page_vo.page }页,共${page_vo.pageCount}页
			</span>
			<a href="exampaperinfo.do?action=search&page=1">首页</a>
			<c:if test="${page_vo.page gt 1 }">
				<a href="exampaperinfo.do?action=search&page=${page_vo.page-1}">上一页</a>
			</c:if>
			<c:if test="${page_vo.page le 1 }">
				<a href="#">上一页</a>
			</c:if>
			<c:if test="${page_vo.page lt page_vo.pageCount }">
				<a href="exampaperinfo.do?action=search&page=${page_vo.page+1}">下一页</a>
			</c:if>
			<c:if test="${page_vo.page ge page_vo.pageCount }">
				<a href="#">下一页</a>
			</c:if>
			<a href="exampaperinfo.do?action=search&page=${page_vo.pageCount}">尾页</a>
		</div>
	</div>
	<br /><br /><br />
	<script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
	<script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
	<script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
	<script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
	<script>
		layui.use(['laydate', 'element', 'laypage', 'layer'], function() {
			$ = layui.jquery;
			lement = layui.element();
			laypage = layui.laypage;
			layer = layui.layer;
		});
		function user_management_add(title, url, w, h) {
			x_admin_show(title, url, w, h);
		}
		function paper_edit(title, url, id, w, h) {
			x_admin_show(title, url, w, h);
		}
		$('.tablelist tbody tr:odd').addClass('odd');
	</script>
</body>
</html>
