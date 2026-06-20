<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="content-type" content="text/html;charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>在线答题平台</title>
	<link rel="shortcut icon" href="http://www.uu710.cn/PC-images/佑佑学习网_站标.ico" type="image/x-icon"/>
<link href="main.css" rel="stylesheet" type="text/css" />
<link href="iconfont.css" rel="stylesheet" type="text/css" />
<link href="test.css" rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/css/responsive.css" rel="stylesheet" type="text/css" />
<style>
.hasBeenAnswer {
	background: #5d9cec;
	color: #fff;
}
.cheat-warning {
	position: fixed;
	top: 0;
	left: 0;
	right: 0;
	background: #FF5722;
	color: white;
	text-align: center;
	padding: 10px;
	z-index: 99999;
	font-weight: bold;
	display: none;
}
</style>

<script type="text/javascript">
// ============================================
// 防作弊脚本 - 页面加载时立即执行
// ============================================
var switchCount = 0;

// a. 禁止复制粘贴
document.oncopy = function() { return false; }
document.oncut = function() { return false; }
document.onpaste = function() { return false; }

// b. 禁止右键菜单
document.oncontextmenu = function() { return false; }

// c. 禁止 F12、Ctrl+U 等开发者工具快捷键
document.onkeydown = function(e) {
	// 禁止 F12
	if (e.keyCode == 123) {
		return false;
	}
	// 禁止 Ctrl+U (查看源代码)
	if (e.ctrlKey && e.keyCode == 85) {
		return false;
	}
	// 禁止 Ctrl+S (保存页面)
	if (e.ctrlKey && e.keyCode == 83) {
		return false;
	}
	// 禁止 Ctrl+Shift+I (开发者工具)
	if (e.ctrlKey && e.shiftKey && e.keyCode == 73) {
		return false;
	}
	// 禁止 Ctrl+Shift+J (开发者工具)
	if (e.ctrlKey && e.shiftKey && e.keyCode == 74) {
		return false;
	}
	// 禁止 Ctrl+Shift+C (开发者工具)
	if (e.ctrlKey && e.shiftKey && e.keyCode == 67) {
		return false;
	}
	return true;
}

// d. 切屏检测 - 使用 Page Visibility API
document.addEventListener('visibilitychange', function() {
	if (document.hidden) {
		switchCount++;
		// 显示警告提示
		var warningDiv = document.getElementById('cheatWarning');
		if (warningDiv) {
			warningDiv.style.display = 'block';
			warningDiv.innerHTML = '检测到切屏行为（第 ' + switchCount + ' 次），考试将被记录！';
			setTimeout(function() {
				warningDiv.style.display = 'none';
			}, 3000);
		}
		// 发送 AJAX 请求记录切屏
		$.post('antischeat.do', {action: 'switch', count: switchCount}, function(data) {
			if (data.success) {
				if (data.cheatFlag == 1) {
					alert('检测到多次切屏，考试将被标记为疑似作弊！');
				}
			}
		}, 'json');
	}
});

// 禁止选中文本（防止通过选中复制）
document.onselectstart = function() {
	return false;
}
</script>

<script type="text/javascript">
<c:if test="${not empty tip_info}">
	alert('${tip_info}');
	window.close();
</c:if>
</script>
</head>
<body>
	<!-- 防作弊警告提示 -->
	<div id="cheatWarning" class="cheat-warning"></div>

	<div class="main">
		<!-- start-->
		<div class="test_main">
			<div class="nr_left">
				<div class="test">
					<form action="answer.do" method="post" id="examForm">
						<div class="test_title">
							<p class="test_time">
								<i class="icon iconfont">&#xe6fb;</i><b class="alt-1" id="countdownTime">00:00</b>
							</p>
							<font><input type="submit" name="test_jiaojuan" value="交卷"></font>
						</div>

						<div class="test_content">
							<div class="test_content_title">
								<h2>单选题</h2>
								<p>
									<span>共</span><i class="content_lit">${paper_list.size()}</i><span>题，</span><span>合计</span><i
										class="content_fs">100</i><span>分</span>
								</p>
							</div>
						</div>
						<div class="test_content_nr">
							<ul>
							<c:forEach items="${paper_list}" var="paper" varStatus="i">
								<li id="qu_0_0">
									
										<div class="test_content_nr_tt">
										<i>${paper.questionNum}</i><span>(${paper.questionScore}分)</span><font>${paper.questionContent}</font><b class="icon iconfont">&#xe881;</b>
										<a href="${pageContext.request.contextPath}/student/discussion/discussioninfo.do?action=list&question_num_id=${paper.questionNum}" target="_blank" title="讨论区" style="float:right;color:#1E9FFF;text-decoration:none;font-size:12px;margin-left:10px;display:inline-block;padding:2px 8px;border:1px solid #1E9FFF;border-radius:3px;">讨论</a>
										</div>
							
								<div class="test_content_nr_main">
									<ul>
									<c:forEach items="${paper.optionList }" var="optioninfo">
										<li class="option"><input type="radio"
										class="radioOrCheck" name="answer_${paper.questionNum}" id="0_answer_1_option_1" value="${optioninfo.optionType}"/>
											<label for="0_answer_1_option_1"> ${optioninfo.optionType }.
													<p class="ue" style="display: inline;">${optioninfo.optionContent}</p>
											</label>
										</li>
									</c:forEach>
									
									
									</ul>
								</div>
							</li>
								
						</c:forEach>

							</ul>
						</div>
				</form>
			</div>	
		</div>
	</div>
			<div class="nr_right">
				<div class="nr_rt_main">
					<div class="rt_nr1">
						<div class="rt_nr1_title">
							<h1>
								<i class="icon iconfont">&#xe692;</i>答题卡
							</h1>
							<p class="test_time">
								<i class="icon iconfont">&#xe6fb;</i><b class="alt-2" id="countdownTime2">00:00</b>
							</p>
						</div>

						<div class="rt_content">
							<div class="rt_content_tt">
								<h2>单选题</h2>
								<p>
									<span>共</span><i class="content_lit">${paper_list.size()}</i><span>题</span>
								</p>
							</div>
							<div class="rt_content_nr answerSheet">
								<ul>

								<c:forEach items="${paper_list}" var="paper" varStatus="i">
								<li><a href="#qu_0_${i.count}">${i.count }</a></li>
								</c:forEach>

								</ul>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!--nr end-->
		<div class="foot"></div>


	<script src="jquery-1.11.3.min.js"></script>
	<script src="jquery.easy-pie-chart.js"></script>
	<!--时间js-->
	<script src="time/jquery.countdown.js"></script>
	<script>
		window.jQuery(function($) {
			"use strict";

			// 从session获取考试开始时间和考试时长（毫秒）
			var startTime = ${sessionScope.exam_start_time != null ? sessionScope.exam_start_time : 0};
			var timeLimit = ${sessionScope.exam_time_limit != null ? sessionScope.exam_time_limit : 90};
			// 计算考试结束时间
			var endTime = new Date(startTime + timeLimit * 60 * 1000);

			// 将结束时间转换为ISO格式字符串供countdown插件使用
			function formatDate(date) {
				var y = date.getFullYear();
				var m = ('0' + (date.getMonth() + 1)).slice(-2);
				var d = ('0' + date.getDate()).slice(-2);
				var h = ('0' + date.getHours()).slice(-2);
				var min = ('0' + date.getMinutes()).slice(-2);
				var s = ('0' + date.getSeconds()).slice(-2);
				return y + '-' + m + '-' + d + 'T' + h + ':' + min + ':' + s;
			}

			var endDateStr = formatDate(endTime);

			// 主倒计时
			$('#countdownTime').attr('datetime', endDateStr);
			$('#countdownTime').countDown({
				css_class : 'countdown-alt-1',
				onTimeElapsed : function() {
					alert('考试时间到，系统将自动提交试卷！');
					document.getElementById('examForm').submit();
				}
			});

			// 右侧答题卡倒计时
			$('#countdownTime2').attr('datetime', endDateStr);
			$('#countdownTime2').countDown({
				css_class : 'countdown-alt-2'
			});

		});

		$(function() {
			$('li.option label').click(
					function() {
						var examId = $(this).closest('.test_content_nr_main')
								.closest('li').attr('id'); // 得到题目ID
						var cardLi = $('a[href=#' + examId + ']'); // 根据题目ID找到对应答题卡
						// 设置已答题
						if (!cardLi.hasClass('hasBeenAnswer')) {
							cardLi.addClass('hasBeenAnswer');
						}

					});
		});
	</script>


</body>

</html>