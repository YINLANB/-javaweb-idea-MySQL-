<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>题目分类管理</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pag.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
    <script type="text/javascript">
        function del(id) {
            if (confirm("您确定要删除该分类吗？删除后该分类下的子分类将变为顶级分类。")) {
                var visitPath = "categoryinfo.do?action=delete&id=" + id;
                location.href = visitPath;
            }
        }
    </script>
</head>
<body>
    <div class="x-nav">
        <span class="layui-breadcrumb">
            <a><cite>首页</cite></a>
            <a><cite>题目分类管理</cite></a>
        </span>
        <a class="layui-btn layui-btn-small" style="line-height:1.6em;margin-top:3px;float:right" href="javascript:location.replace(location.href);" title="刷新"><i class="layui-icon" style="line-height:30px">ဂ</i></a>
    </div>
    <div class="x-body">
        <div class="tools">
            ${tip_info}
            <ul class="toolbar">
                <li onclick="user_management_add('添加分类','categoryinfo.do?action=enter_add','600','400')">
                    <span><img src="${pageContext.request.contextPath}/images/t01.png" /></span>添加
                </li>
            </ul>
        </div>
        <div class="table-wrapper">
        <table class="tablelist">
            <thead>
                <tr>
                    <th>编号</th>
                    <th>分类名称</th>
                    <th>上级分类</th>
                    <th>排序</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${category_list}" var="category" varStatus="i">
                    <tr>
                        <td class="td-manage">${i.count}</td>
                        <td class="center">
                            <c:if test="${category.parentId != 0}">|-- </c:if>${category.categoryName}
                        </td>
                        <td class="center">
                            <c:choose>
                                <c:when test="${category.parentId == 0}">顶级分类</c:when>
                                <c:otherwise>
                                    <c:forEach items="${category_list}" var="parent">
                                        <c:if test="${parent.id == category.parentId}">${parent.categoryName}</c:if>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td class="center">${category.sortOrder}</td>
                        <td class="td-manage">
                            <a title="编辑" href="#"
                               onclick="user_management_edit('修改分类','categoryinfo.do?action=enter_update&id=${category.id}','600','400')"
                               class="ml-5" style="text-decoration:none">
                                <i class="layui-icon">&#xe642;</i>
                            </a>
                            <a title="删除" href="#" onclick="del('${category.id}')"
                               style="text-decoration:none">
                                <i class="layui-icon">&#xe640;</i>
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        </div>
    </div>
    <br /><br /><br />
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

        /*添加*/
        function user_management_add(title, url, w, h) {
            x_admin_show(title, url, w, h);
        }
        /*编辑*/
        function user_management_edit(title, url, id, w, h) {
            x_admin_show(title, url, w, h);
        }

        $('.tablelist tbody tr:odd').addClass('odd');
    </script>
</body>
</html>
