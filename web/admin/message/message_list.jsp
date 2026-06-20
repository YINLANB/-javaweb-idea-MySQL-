<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>消息管理</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pag.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
    <script type="text/javascript">
    function del(id){
        if(confirm("您确定要删除该消息吗?")){
            var visitPath="messageinfo.do?action=delete&id="+id;
            location.href=visitPath;
        }
    }
    </script>
</head>
<body>
        <div class="x-nav">
            <span class="layui-breadcrumb">
              <a><cite>首页</cite></a>
              <a><cite>消息管理</cite></a>
            </span>

        </div>
    <div class="x-body">
      <div class="tools">
      ${tip_info }
        <ul class="toolbar">
        <li onclick="user_management_add('发送消息','messageinfo.do?action=enter_add','650','550')"><span><img src="${pageContext.request.contextPath}/images/t01.png" /></span>发送消息</li>
      </ul>
   </div>
            <div class="table-wrapper">
            <table class="tablelist">
                <thead>
                    <tr>
                        <th>标题</th>
                        <th>发送者</th>
                        <th>接收者</th>
                        <th>类型</th>
                        <th>已读状态</th>
                        <th>发送时间</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${page_vo.list }" var="msg">
                    <tr>
                        <td class="center">
                            <a href="messageinfo.do?action=read&id=${msg.id}" style="text-decoration:none;color:#1E9FFF;">${msg.title}</a>
                        </td>
                        <td class="center">${msg.senderName}</td>
                        <td class="center">
                            <c:choose>
                                <c:when test="${msg.receiver eq 0}"><span style="color:#FF5722;">全体学生</span></c:when>
                                <c:otherwise>ID: ${msg.receiver}</c:otherwise>
                            </c:choose>
                        </td>
                        <td class="center">
                            <c:if test="${msg.msgType eq 1}"><span style="color:#009688;">通知</span></c:if>
                            <c:if test="${msg.msgType eq 2}"><span style="color:#FFB800;">公告</span></c:if>
                        </td>
                        <td class="center">
                            <c:if test="${msg.isRead eq 0}"><span style="color:#FF5722;">未读</span></c:if>
                            <c:if test="${msg.isRead eq 1}"><span style="color:#5FB878;">已读</span></c:if>
                        </td>
                        <td class="center">
                            <fmt:formatDate value="${msg.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/>
                        </td>
                        <td class="td-manage">
                            <a title="查看" href="messageinfo.do?action=read&id=${msg.id}"
                               style="text-decoration:none">
                                <i class="layui-icon">&#xe631;</i></a>
                            <a title="删除" href="#" onclick="del('${msg.id}')"
                               style="text-decoration:none">
                                <i class="layui-icon">&#xe640;</i></a>
                        </td>
                    </tr>
                    </c:forEach>
                </tbody>
            </table>
            </div>
   <div class="turnPage center fr">
           <span style="margin-right:20px;">共${page_vo.recordCount}条记录,当前第${page_vo.page }页,共${page_vo.pageCount}页  </span>
       <a href="messageinfo.do?action=list&page=1">首页</a>
       <c:if test="${page_vo.page gt 1 }">
       <a href="messageinfo.do?action=list&page=${page_vo.page-1}">上一页</a>
       </c:if>
       <c:if test="${page_vo.page le 1 }">
       <a href="#">上一页</a>
       </c:if>
       <c:if test="${page_vo.page lt page_vo.pageCount }">
       <a href="messageinfo.do?action=list&page=${page_vo.page+1}">下一页</a>
       </c:if>
        <c:if test="${page_vo.page ge page_vo.pageCount }">
       <a href="#">下一页</a>
       </c:if>

       <a href="messageinfo.do?action=list&page=${page_vo.pageCount}">尾页</a>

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

            function user_management_add(title,url,w,h){
                x_admin_show(title,url,w,h);
            }
            function user_management_edit(title,url,id,w,h){
                x_admin_show(title,url,w,h);
            }

    $('.tablelist tbody tr:odd').addClass('odd');
            </script>
    </body>
</html>
