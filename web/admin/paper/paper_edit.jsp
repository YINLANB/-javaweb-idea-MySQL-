<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
   <meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
   <title>试题管理-编辑</title>
   
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/x-admin.css" media="all" />
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css" media="all" />
   <script type="text/javascript">
function modify() {
	  var question_num=document.getElementById("question_num").value;

	  if(null==question_num || question_num==''){
		  alert("请输入题号");
		  return;
	  }
	  var form=document.getElementById("modifyform");
	  form.submit();
}
</script>
</head>    
<body>
   <div class="x-body">
       <form action="paperinfo.do" method="post">
         <input type="hidden" name="action" value="update"/>
		 <input type="hidden" name="id" value="${paper_info.id}"/>
			
                <div class="layui-form-item">
                    <label class="layui-form-label"> 题号 </label>
                    <div class="layui-input-inline">
                        <input type="text" name="question_num" value="${paper_info.questionNum}" class="layui-input">
                    </div> 
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">题目</label>
                    <div class="layui-input-inline">
                        <input type="text" name="question_content" value="${paper_info.questionContent}" class="layui-input">
                    </div> 
                </div>
               
                <div class="layui-form-item">
                    <label class="layui-form-label">得分 </label>
                    <div class="layui-input-inline">
                        <input type="text" name="question_score" value="${paper_info.questionScore}" class="layui-input">
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">答案 </label>
                    <div class="layui-input-inline">
                    	<select name="question_answer" style="width: 80px">
						<option value="A"
						<c:if test="${paper_info.questionAnswer eq 'A'}">
						selected="selected"
						</c:if>
						>A</option>
						<option value="B"
						<c:if test="${paper_info.questionAnswer eq 'B'}">
						selected="selected"
						</c:if>
						>B</option>
						<option value="C"
						<c:if test="${paper_info.questionAnswer eq 'C'}">
						selected="selected"
						</c:if>
						>C</option>
						<option value="D"
						<c:if test="${paper_info.questionAnswer eq 'D'}">
						selected="selected"
						</c:if>
						>D</option>
					</select>

                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">考试时长 </label>
                    <div class="layui-input-inline">
                        <input type="text" name="time_limit" value="${paper_info.timeLimit}" class="layui-input">
                    </div>
                    <div class="layui-form-mid layui-word-aux">单位：分钟</div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">题目分类</label>
                    <div class="layui-input-inline">
                        <select name="category_id">
                            <option value="">请选择分类</option>
                            <c:forEach items="${category_list}" var="cat">
                                <c:if test="${cat.parentId == 0}">
                                    <optgroup label="${cat.categoryName}">
                                        <option value="${cat.id}"
                                            <c:if test="${paper_info.categoryId == cat.id}">selected="selected"</c:if>
                                        >${cat.categoryName}（全部）</option>
                                        <c:forEach items="${category_list}" var="sub">
                                            <c:if test="${sub.parentId == cat.id}">
                                                <option value="${sub.id}"
                                                    <c:if test="${paper_info.categoryId == sub.id}">selected="selected"</c:if>
                                                >&nbsp;&nbsp;&nbsp;&nbsp;${sub.categoryName}</option>
                                            </c:if>
                                        </c:forEach>
                                    </optgroup>
                                </c:if>
                            </c:forEach>
                        </select>
                    </div>
                </div>
                <div class="layui-form-item">
                    <label class="layui-form-label">难度</label>
                    <div class="layui-input-inline">
                        <select name="difficulty">
                            <option value="">请选择难度</option>
                            <option value="1" <c:if test="${paper_info.difficulty == 1}">selected="selected"</c:if>>简单</option>
                            <option value="2" <c:if test="${paper_info.difficulty == 2}">selected="selected"</c:if>>中等</option>
                            <option value="3" <c:if test="${paper_info.difficulty == 3}">selected="selected"</c:if>>困难</option>
                        </select>
                    </div>
                </div>
                <div class="layui-form-item">
                    <label for="L_sign" class="layui-form-label"></label>
                    <button class="layui-btn" key="set-mine" onclick="javascript:modify()"> 提交</button>
                </div>
            </form>
        </div>
        <script src="${pageContext.request.contextPath}/lib/layui/layui.js" charset="utf-8">
        </script>
        <script src="${pageContext.request.contextPath}/js/x-layui.js" charset="utf-8">
        </script>
        <script>
            layui.use(['form','layer'], function(){
                $ = layui.jquery;
              var form = layui.form()
              ,layer = layui.layer; 
            });
        </script>
    </body>

</html>
