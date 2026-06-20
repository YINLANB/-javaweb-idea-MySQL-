<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>发送消息</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
</head>
<body>
    <div class="x-body">
        <form action="messageinfo.do" method="post" id="messageForm">
            <input type="hidden" name="action" value="add" />
            <div class="layui-form-item">
                <label class="layui-form-label"><span class="x-red">*</span>消息标题</label>
                <div class="layui-input-inline" style="width:400px;">
                    <input type="text" name="title" id="title" class="layui-input" placeholder="请输入消息标题">
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label"><span class="x-red">*</span>消息内容</label>
                <div class="layui-input-inline" style="width:400px;">
                    <textarea name="content" id="content" class="layui-textarea" rows="8" placeholder="请输入消息内容，支持简单HTML格式"></textarea>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label"><span class="x-red">*</span>接收者</label>
                <div class="layui-input-inline" style="width:400px;">
                    <select name="receiver" id="receiver" lay-filter="receiver">
                        <option value="0">全体学生</option>
                        <c:forEach items="${student_list}" var="student">
                            <option value="${student.id}">${student.studentNum} - ${student.studentName}</option>
                        </c:forEach>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label"><span class="x-red">*</span>消息类型</label>
                <div class="layui-input-inline" style="width:400px;">
                    <select name="msg_type" id="msg_type">
                        <option value="1">通知</option>
                        <option value="2">公告</option>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label"></label>
                <button class="layui-btn" type="button" onclick="submitForm()">发送</button>
            </div>
        </form>
    </div>
    <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
    <script>
        function submitForm() {
            var title = document.getElementById("title").value;
            var content = document.getElementById("content").value;
            if (title == null || title == "") {
                alert("请输入消息标题！");
                return;
            }
            if (content == null || content == "") {
                alert("请输入消息内容！");
                return;
            }
            document.getElementById("messageForm").submit();
        }
    </script>
</body>
</html>
