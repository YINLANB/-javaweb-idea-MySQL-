<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8">
<title>错题重做 - 在线答题平台</title>
    <link rel="shortcut icon" href="http://www.uu710.cn/PC-images/佑佑学习网_站标.ico" type="image/x-icon"/>
<link href="${pageContext.request.contextPath}/student/main.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/student/iconfont.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/student/test.css" rel="stylesheet" type="text/css" />
<style>
.wrong-answer {
    color: #FF5722;
    font-weight: bold;
    background: #FFF0EB;
    padding: 2px 8px;
    border-radius: 3px;
}
.correct-answer {
    color: #009688;
    font-weight: bold;
    background: #E8F5E9;
    padding: 2px 8px;
    border-radius: 3px;
}
.info-bar {
    background: #F5F5F5;
    padding: 10px 20px;
    margin-bottom: 15px;
    border-radius: 4px;
    font-size: 14px;
    color: #666;
}
.info-bar span {
    margin-right: 20px;
}
.info-bar .label {
    color: #999;
}
</style>
</head>
<body>
    <div class="main">
        <div class="test_main">
            <div class="nr_left">
                <div class="test">
                    <div class="info-bar">
                        <span><span class="label">题目编号：</span>${wrong_question.questionNumId}</span>
                        <span><span class="label">分值：</span>${paper_info.questionScore}分</span>
                        <span>
                            <span class="label">你的答案：</span>
                            <span class="wrong-answer">${wrong_question.studentAnswer}</span>
                        </span>
                        <span>
                            <span class="label">正确答案：</span>
                            <span class="correct-answer">${wrong_question.correctAnswer}</span>
                        </span>
                    </div>

                    <form action="wrongquestioninfo.do?action=submit_review" method="post" id="reviewForm">
                        <input type="hidden" name="wrong_id" value="${wrong_question.id}" />
                        <div class="test_content">
                            <div class="test_content_title">
                                <h2>错题重做</h2>
                            </div>
                        </div>
                        <div class="test_content_nr">
                            <ul>
                                <li id="qu_0_0">
                                    <div class="test_content_nr_tt">
                                        <i>${wrong_question.questionNumId}</i>
                                        <span>(${paper_info.questionScore}分)</span>
                                        <font>${paper_info.questionContent}</font>
                                    </div>
                                    <div class="test_content_nr_main">
                                        <ul>
                                            <c:forEach items="${paper_info.optionList}" var="optioninfo">
                                                <li class="option">
                                                    <input type="radio"
                                                        class="radioOrCheck"
                                                        name="student_answer"
                                                        id="option_${optioninfo.optionType}"
                                                        value="${optioninfo.optionType}" />
                                                    <label for="option_${optioninfo.optionType}">
                                                        ${optioninfo.optionType}.
                                                        <p class="ue" style="display: inline;">${optioninfo.optionContent}</p>
                                                    </label>
                                                </li>
                                            </c:forEach>
                                        </ul>
                                    </div>
                                </li>
                            </ul>
                        </div>
                        <div style="text-align:center; padding:20px 0;">
                            <input type="submit" value="提交答案"
                                   style="padding:10px 40px; background:#1E9FFF; color:#fff; border:none; border-radius:4px; cursor:pointer; font-size:16px;" />
                            <a href="wrongquestioninfo.do?action=list"
                               style="margin-left:20px; padding:10px 40px; background:#999; color:#fff; border:none; border-radius:4px; text-decoration:none; font-size:16px;">
                                返回错题本
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script>
        // 检查是否已选择答案
        document.getElementById('reviewForm').onsubmit = function(e) {
            var radios = document.getElementsByName('student_answer');
            var selected = false;
            for (var i = 0; i < radios.length; i++) {
                if (radios[i].checked) {
                    selected = true;
                    break;
                }
            }
            if (!selected) {
                alert('请选择一个答案！');
                e.preventDefault();
                return false;
            }
            return confirm('确定提交答案吗？');
        };
    </script>
</body>
</html>
