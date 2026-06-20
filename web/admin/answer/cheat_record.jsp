<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>作弊记录管理</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pag.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
</head>
<body>
        <div class="x-nav">
            <span class="layui-breadcrumb">
              <a><cite>首页</cite></a>
              <a><cite>作弊记录管理</cite></a>
            </span>

        </div>
	<div class="x-body">
      <div class="tools">
        <ul class="toolbar">
        <li><span><img src="${pageContext.request.contextPath}/images/t03.png" /></span>疑似作弊记录</li>
      </ul>
   </div>
            <div class="table-wrapper">
            <table class="tablelist">
                <thead>
                    <tr>
                        <th>学号</th>
                        <th>学生姓名</th>
                        <th>切屏次数</th>
                        <th>作弊标记</th>
                        <th>考试时间</th>
                        <th>提交时间</th>
                    </tr>
                </thead>
                <tbody>
                	<c:forEach items="${pageVO.list}" var="answer">
                    <tr>
                    <td class="center">${answer.studentInfo.studentNum}</td>
					<td class="center">${answer.studentInfo.studentName}</td>
					<td class="center">
					    <c:choose>
					        <c:when test="${answer.switchCount >= 5}">
					            <span style="color:#FF5722;font-weight:bold;">${answer.switchCount} 次</span>
					        </c:when>
					        <c:when test="${answer.switchCount >= 3}">
					            <span style="color:#FF9800;font-weight:bold;">${answer.switchCount} 次</span>
					        </c:when>
					        <c:otherwise>
					            ${answer.switchCount} 次
					        </c:otherwise>
					    </c:choose>
					</td>
					<td class="center">
					    <c:choose>
					        <c:when test="${answer.cheatFlag eq 1}">
					            <span style="color:#FF5722;font-weight:bold;">疑似作弊</span>
					        </c:when>
					        <c:otherwise>
					            <span style="color:#4CAF50;">正常</span>
					        </c:otherwise>
					    </c:choose>
					</td>
					<td class="center">
					    <c:if test="${answer.startTime != null}">
					        ${answer.startTime}
					    </c:if>
					</td>
					<td class="center">
					    <c:if test="${answer.submitTime != null}">
					        ${answer.submitTime}
					    </c:if>
					</td>
                    </tr>
                    </c:forEach>
                    <c:if test="${empty pageVO.list}">
                    <tr>
                        <td colspan="6" class="center" style="padding:20px;color:#999;">暂无疑似作弊记录</td>
                    </tr>
                    </c:if>
                </tbody>
            </table>
            </div>
   <div class="turnPage center fr">
	       <span style="margin-right:20px;">共${pageVO.recordCount}条记录,当前第${pageVO.page}页,共${pageVO.pageCount}页  </span>
	   <a href="cheatrecord.do?action=list&page=1">首页</a>
	   <c:if test="${pageVO.page gt 1 }">
	   <a href="cheatrecord.do?action=list&page=${pageVO.page-1}">上一页</a>
	   </c:if>
	   <c:if test="${pageVO.page le 1 }">
	   <a href="#">上一页</a>
	   </c:if>
	   <c:if test="${pageVO.page lt pageVO.pageCount }">
	   <a href="cheatrecord.do?action=list&page=${pageVO.page+1}">下一页</a>
	   </c:if>
	    <c:if test="${pageVO.page ge pageVO.pageCount }">
	   <a href="#">下一页</a>
	   </c:if>

	   <a href="cheatrecord.do?action=list&page=${pageVO.pageCount}">尾页</a>

</div>
</div>
<br />
<br />
<br />
        <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
        <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
<script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
<script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
        <script>
            layui.use(['laydate','element','laypage','layer'], function(){
                $ = layui.jquery;
              lement = layui.element();
              laypage = layui.laypage;
              layer = layui.layer;

            });

	$('.tablelist tbody tr:odd').addClass('odd');
            </script>
    </body>
</html>
