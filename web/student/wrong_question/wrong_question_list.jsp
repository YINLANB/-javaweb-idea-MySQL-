<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>错题本</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/pag.css" media="all">
<script type="text/javascript">
    function delWrong(id) {
        if (confirm("确定要从错题本中删除此题吗？")) {
            location.href = "wrongquestioninfo.do?action=delete&id=" + id;
        }
    }
    function reviewWrong(id) {
        location.href = "wrongquestioninfo.do?action=review&id=" + id;
    }
</script>
</head>
<body>

    <div class="x-nav">
        <span class="layui-breadcrumb">
            <a><cite>首页</cite></a>
            <a><cite>错题本</cite></a>
        </span>
    </div>
    <div class="x-body">
        <div class="tools">
            <ul class="toolbar">
                <li style="color:#FF5722; font-weight:bold;">
                    共 ${record_count} 道错题
                </li>
            </ul>
        </div>

        <c:choose>
            <c:when test="${empty wrong_list}">
                <div style="text-align:center; padding:50px 0; color:#999;">
                    <p style="font-size:16px;">暂无错题记录</p>
                    <p style="font-size:13px; margin-top:8px;">继续努力，加油！</p>
                </div>
            </c:when>
            <c:otherwise>
                <table class="tablelist">
                    <thead>
                        <tr>
                            <th>题目编号</th>
                            <th>题目内容</th>
                            <th>学生答案</th>
                            <th>正确答案</th>
                            <th>分值</th>
                            <th>添加时间</th>
                            <th>操作</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${wrong_list}" var="wq">
                            <tr>
                                <td class="center">${wq.questionNumId}</td>
                                <td class="center" style="max-width:300px; text-align:left; padding-left:10px;">
                                    ${wq.questionContent}
                                </td>
                                <td class="center">
                                    <span style="color:#FF5722; font-weight:bold;">${wq.studentAnswer}</span>
                                </td>
                                <td class="center">
                                    <span style="color:#009688; font-weight:bold;">${wq.correctAnswer}</span>
                                </td>
                                <td class="center">${wq.questionScore}分</td>
                                <td class="center">${wq.createTime}</td>
                                <td class="td-manage">
                                    <a title="重做" href="javascript:;"
                                       onclick="reviewWrong('${wq.id}')"
                                       style="text-decoration:none; color:#1E9FFF; margin-right:10px;">
                                        <i class="layui-icon">&#xe642;</i>重做
                                    </a>
                                    <a title="删除" href="#"
                                       onclick="delWrong('${wq.id}')"
                                       style="text-decoration:none; color:#FF5722;">
                                        <i class="layui-icon">&#xe640;</i>删除
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
    <br/>
    <br/>
    <br/>
    <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/jquery2.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/js.js" charset="utf-8"></script>
    <script>
        layui.use(['laydate', 'element', 'laypage', 'layer'], function() {
            $ = layui.jquery;
            element = layui.element();
            laypage = layui.laypage;
            layer = layui.layer;
        });
        $('.tablelist tbody tr:odd').addClass('odd');
    </script>
</body>
</html>
