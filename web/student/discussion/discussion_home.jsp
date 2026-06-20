<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>讨论区</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
    <style>
        .question-card {
            background: #fff;
            border: 1px solid #e6e6e6;
            border-radius: 4px;
            padding: 15px 20px;
            margin-bottom: 12px;
            display: flex;
            justify-content: space-between;
            align-items: center;
            transition: box-shadow 0.2s;
        }
        .question-card:hover {
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        .question-info {
            flex: 1;
        }
        .question-title {
            font-size: 15px;
            color: #333;
            font-weight: bold;
            margin-bottom: 5px;
        }
        .question-title a {
            color: #333;
            text-decoration: none;
        }
        .question-title a:hover {
            color: #1E9FFF;
        }
        .question-score {
            font-size: 12px;
            color: #999;
        }
        .question-action {
            margin-left: 20px;
        }
        .discussion-badge {
            display: inline-block;
            background: #1E9FFF;
            color: #fff;
            font-size: 12px;
            padding: 4px 10px;
            border-radius: 12px;
            text-decoration: none;
            white-space: nowrap;
        }
        .discussion-badge:hover {
            background: #0d8cd7;
            color: #fff;
        }
        .page-title {
            font-size: 18px;
            color: #333;
            margin-bottom: 20px;
            padding-bottom: 10px;
            border-bottom: 2px solid #1E9FFF;
        }
        .empty-tip {
            text-align: center;
            color: #999;
            padding: 60px 0;
            font-size: 14px;
        }
    </style>
</head>
<body>
    <div class="x-nav">
        <span class="layui-breadcrumb">
            <a><cite>首页</cite></a>
            <a><cite>讨论区</cite></a>
        </span>
    </div>

    <div class="x-body">
        <div class="page-title">
            <i class="layui-icon" style="font-size:20px;">&#xe63a;</i> 讨论区 - 选择题目参与讨论
        </div>

        <c:forEach items="${questionList}" var="item">
            <div class="question-card">
                <div class="question-info">
                    <div class="question-title">
                        <a href="discussioninfo.do?action=list&question_num_id=${item.questionNum}">
                            题目 #${item.questionNum}：${item.questionContent}
                        </a>
                    </div>
                    <div class="question-score">分值：${item.questionScore}分</div>
                </div>
                <div class="question-action">
                    <a href="discussioninfo.do?action=list&question_num_id=${item.questionNum}"
                       class="discussion-badge">
                        <c:choose>
                            <c:when test="${item.discussionCount > 0}">
                                ${item.discussionCount} 条讨论
                            </c:when>
                            <c:otherwise>
                                参与讨论
                            </c:otherwise>
                        </c:choose>
                    </a>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty questionList}">
            <div class="empty-tip">
                <i class="layui-icon" style="font-size:40px;color:#ddd;">&#xe63a;</i>
                <p>暂无题目，无法进入讨论区。</p>
            </div>
        </c:if>
    </div>

    <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
    <script>
        layui.use(['layer'], function(){
            var layer = layui.layer;
        });
    </script>
</body>
</html>
