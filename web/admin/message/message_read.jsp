<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>查看消息</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
    <style>
        .msg-detail { padding: 20px; }
        .msg-detail .msg-title { font-size: 18px; font-weight: bold; color: #333; margin-bottom: 15px; padding-bottom: 10px; border-bottom: 2px solid #1E9FFF; }
        .msg-detail .msg-meta { color: #999; font-size: 13px; margin-bottom: 20px; line-height: 2; }
        .msg-detail .msg-meta span { margin-right: 20px; }
        .msg-detail .msg-content { font-size: 14px; color: #555; line-height: 1.8; padding: 15px; background: #f8f8f8; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="x-body">
        <div class="msg-detail">
            <div class="msg-title">${message.title}</div>
            <div class="msg-meta">
                <span><strong>发送者：</strong>${message.senderName}</span>
                <span><strong>接收者：</strong>
                    <c:choose>
                        <c:when test="${message.receiver eq 0}">全体学生</c:when>
                        <c:otherwise>ID: ${message.receiver}</c:otherwise>
                    </c:choose>
                </span>
                <span><strong>类型：</strong>
                    <c:if test="${message.msgType eq 1}">通知</c:if>
                    <c:if test="${message.msgType eq 2}">公告</c:if>
                </span>
                <span><strong>时间：</strong><fmt:formatDate value="${message.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/></span>
            </div>
            <div class="msg-content">
                ${message.content}
            </div>
        </div>
        <div style="text-align:center;margin-top:20px;">
            <button class="layui-btn" onclick="history.back()">返回</button>
        </div>
    </div>
</body>
</html>
