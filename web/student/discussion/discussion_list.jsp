<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
    <title>讨论区</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
    <style>
        /* 讨论区卡片样式 */
        .discussion-card {
            background: #fff;
            border: 1px solid #e6e6e6;
            border-radius: 4px;
            padding: 15px;
            margin-bottom: 15px;
            transition: box-shadow 0.2s;
        }
        .discussion-card:hover {
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }
        .discussion-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 10px;
        }
        .discussion-author {
            font-weight: bold;
            color: #1E9FFF;
            font-size: 14px;
        }
        .discussion-time {
            color: #999;
            font-size: 12px;
        }
        .discussion-content {
            color: #333;
            font-size: 14px;
            line-height: 1.6;
            word-wrap: break-word;
            margin-bottom: 10px;
        }
        .discussion-actions {
            display: flex;
            gap: 15px;
        }
        .discussion-actions a {
            color: #999;
            font-size: 12px;
            text-decoration: none;
            cursor: pointer;
        }
        .discussion-actions a:hover {
            color: #1E9FFF;
        }
        .discussion-actions a.delete-btn:hover {
            color: #FF5722;
        }

        /* 回复区域样式 */
        .reply-list {
            margin-left: 30px;
            padding-left: 15px;
            border-left: 3px solid #1E9FFF;
        }
        .reply-card {
            background: #f8f8f8;
            border: 1px solid #eee;
            border-radius: 4px;
            padding: 12px;
            margin-bottom: 10px;
        }
        .reply-card:last-child {
            margin-bottom: 0;
        }

        /* 发表评论表单 */
        .add-discussion-form {
            background: #fff;
            border: 1px solid #e6e6e6;
            border-radius: 4px;
            padding: 20px;
            margin-bottom: 20px;
        }
        .add-discussion-form h3 {
            margin: 0 0 15px 0;
            font-size: 16px;
            color: #333;
        }

        /* 回复弹窗表单 */
        .reply-form {
            display: none;
            padding: 20px;
        }
        .reply-form textarea {
            width: 100%;
            min-height: 80px;
            border: 1px solid #ddd;
            border-radius: 4px;
            padding: 10px;
            font-size: 14px;
            resize: vertical;
            margin-bottom: 10px;
            box-sizing: border-box;
        }

        /* 题目信息 */
        .question-info {
            background: #f0f7ff;
            border: 1px solid #d0e3f7;
            border-radius: 4px;
            padding: 15px;
            margin-bottom: 20px;
        }
        .question-info h3 {
            margin: 0 0 8px 0;
            font-size: 15px;
            color: #333;
        }
        .question-info p {
            margin: 0;
            color: #666;
            font-size: 13px;
        }

        /* 评论数量显示 */
        .comment-count {
            color: #999;
            font-size: 13px;
            margin-bottom: 15px;
        }

        /* 无评论提示 */
        .no-comment {
            text-align: center;
            color: #999;
            padding: 40px 0;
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
        <!-- 题目信息 -->
        <div class="question-info">
            <h3>题目 #${questionNumId}</h3>
            <p>以下是该题目的讨论区，你可以发表看法或回复其他同学的评论。</p>
        </div>

        <!-- 发表评论表单 -->
        <div class="add-discussion-form">
            <h3>发表新评论</h3>
            <form action="discussioninfo.do?action=add" method="post" id="addForm">
                <input type="hidden" name="question_num_id" value="${questionNumId}" />
                <textarea name="content" id="addContent" placeholder="请输入你的评论内容..." style="width:100%;min-height:80px;border:1px solid #ddd;border-radius:4px;padding:10px;font-size:14px;resize:vertical;margin-bottom:10px;box-sizing:border-box;"></textarea>
                <button type="submit" class="layui-btn layui-btn-normal" onclick="return checkAddContent()">发表评论</button>
            </form>
        </div>

        <!-- 评论数量 -->
        <div class="comment-count">
            共 <strong>${recordCount}</strong> 条评论
        </div>

        <!-- 评论列表 -->
        <c:forEach items="${discussionTree}" var="topComment">
            <div class="discussion-card">
                <div class="discussion-header">
                    <span class="discussion-author">${topComment.studentName}</span>
                    <span class="discussion-time">
                        <fmt:formatDate value="${topComment.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/>
                    </span>
                </div>
                <div class="discussion-content">${topComment.content}</div>
                <div class="discussion-actions">
                    <a onclick="showReplyForm(${topComment.id})">回复</a>
                    <c:if test="${topComment.studentNum eq current_student_num}">
                        <a class="delete-btn" onclick="deleteDiscussion(${topComment.id})">删除</a>
                    </c:if>
                </div>

                <!-- 回复表单（默认隐藏） -->
                <div id="replyForm_${topComment.id}" class="reply-form">
                    <form action="discussioninfo.do?action=reply" method="post">
                        <input type="hidden" name="question_num_id" value="${questionNumId}" />
                        <input type="hidden" name="parent_id" value="${topComment.id}" />
                        <textarea name="content" placeholder="回复 ${topComment.studentName}..." required></textarea>
                        <button type="submit" class="layui-btn layui-btn-sm layui-btn-normal">提交回复</button>
                        <button type="button" class="layui-btn layui-btn-sm" onclick="hideReplyForm(${topComment.id})">取消</button>
                    </form>
                </div>

                <!-- 回复列表 -->
                <c:if test="${not empty topComment.replyList}">
                    <div class="reply-list">
                        <c:forEach items="${topComment.replyList}" var="reply">
                            <div class="reply-card">
                                <div class="discussion-header">
                                    <span class="discussion-author">${reply.studentName}</span>
                                    <span class="discussion-time">
                                        <fmt:formatDate value="${reply.createTime}" pattern="yyyy-MM-dd HH:mm:ss"/>
                                    </span>
                                </div>
                                <div class="discussion-content">${reply.content}</div>
                                <div class="discussion-actions">
                                    <c:if test="${reply.studentNum eq current_student_num}">
                                        <a class="delete-btn" onclick="deleteDiscussion(${reply.id})">删除</a>
                                    </c:if>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:if>
            </div>
        </c:forEach>

        <!-- 无评论提示 -->
        <c:if test="${empty discussionTree}">
            <div class="no-comment">
                <i class="layui-icon" style="font-size:40px;color:#ddd;">&#xe63a;</i>
                <p>暂无评论，快来发表第一条评论吧！</p>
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

        // 显示回复表单
        function showReplyForm(id) {
            // 隐藏所有回复表单
            var forms = document.querySelectorAll('.reply-form');
            for (var i = 0; i < forms.length; i++) {
                forms[i].style.display = 'none';
            }
            // 显示当前回复表单
            var form = document.getElementById('replyForm_' + id);
            if (form) {
                form.style.display = 'block';
                // 聚焦到textarea
                var textarea = form.querySelector('textarea');
                if (textarea) textarea.focus();
            }
        }

        // 隐藏回复表单
        function hideReplyForm(id) {
            var form = document.getElementById('replyForm_' + id);
            if (form) {
                form.style.display = 'none';
            }
        }

        // 删除评论
        function deleteDiscussion(id) {
            if (confirm('确定要删除这条评论吗？')) {
                window.location.href = 'discussioninfo.do?action=delete&id=' + id + '&question_num_id=${questionNumId}';
            }
        }

        // 校验评论内容
        function checkAddContent() {
            var content = document.getElementById('addContent').value.trim();
            if (content === '') {
                alert('评论内容不能为空！');
                return false;
            }
            return true;
        }
    </script>
</body>
</html>
