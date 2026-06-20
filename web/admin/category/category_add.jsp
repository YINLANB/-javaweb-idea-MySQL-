<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>添加分类</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all">
</head>
<body>
    <div class="x-body">
        <form action="categoryinfo.do" method="post">
            <input type="hidden" name="action" value="add" />
            <div class="layui-form-item">
                <label class="layui-form-label">
                    <span class="x-red">*</span>分类名称
                </label>
                <div class="layui-input-inline">
                    <input type="text" name="category_name" class="layui-input" required>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">上级分类</label>
                <div class="layui-input-inline">
                    <select name="parent_id">
                        <option value="0">顶级分类</option>
                        <c:forEach items="${category_list}" var="cat">
                            <c:if test="${cat.parentId == 0}">
                                <option value="${cat.id}">${cat.categoryName}</option>
                            </c:if>
                        </c:forEach>
                    </select>
                </div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label">排序序号</label>
                <div class="layui-input-inline">
                    <input type="number" name="sort_order" class="layui-input" value="0">
                </div>
                <div class="layui-form-mid layui-word-aux">数值越小越靠前</div>
            </div>
            <div class="layui-form-item">
                <label class="layui-form-label"></label>
                <button class="layui-btn">添加</button>
            </div>
        </form>
    </div>
    <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8"></script>
    <script>
        layui.use(['form'], function(){
            var form = layui.form();
        });
    </script>
</body>
</html>
