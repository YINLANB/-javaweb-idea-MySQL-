<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
<title>佑佑学习网提供技术支持</title>
<link rel="stylesheet" type="text/css" href="css/public.css" />
<link rel="stylesheet" type="text/css" href="css/responsive.css" />
<script type="text/javascript" src="js/jquery.min.js"></script>
<script type="text/javascript" src="js/public.js"></script>
<script type="text/javascript" src="js/external.js"></script>
 <script type="text/javascript">
 function adminlogout() {
		parent.location.href="adminlogout.do";
	}
 function studentlogout() {
		parent.location.href="studentlogout.do";
	}
 /* 移动端菜单切换功能 */
 function toggleLeftMenu() {
	 try {
		 var leftFrame = parent.document.getElementsByName('leftmenu')[0];
		 if (leftFrame) {
			 var leftDoc = leftFrame.contentDocument || leftFrame.contentWindow.document;
			 var container = leftDoc.querySelector('.container');
			 var mobileOverlay = leftDoc.querySelector('.mobile-overlay');
			 var menuBtn = document.querySelector('.mobile-menu-btn');

			 if (container) {
				 var isOpen = container.classList.contains('menu-open');
				 if (isOpen) {
					 container.classList.remove('menu-open');
					 if (mobileOverlay) mobileOverlay.classList.remove('active');
					 if (menuBtn) menuBtn.classList.remove('active');
				 } else {
					 container.classList.add('menu-open');
					 if (mobileOverlay) mobileOverlay.classList.add('active');
					 if (menuBtn) menuBtn.classList.add('active');
				 }
			 }
		 }
	 } catch(e) {
		 /* 跨域时无法操作，静默失败 */
	 }
 }
 function closeLeftMenu() {
	 try {
		 var leftFrame = parent.document.getElementsByName('leftmenu')[0];
		 if (leftFrame) {
			 var leftDoc = leftFrame.contentDocument || leftFrame.contentWindow.document;
			 var container = leftDoc.querySelector('.container');
			 var mobileOverlay = leftDoc.querySelector('.mobile-overlay');
			 var menuBtn = document.querySelector('.mobile-menu-btn');
			 if (container) container.classList.remove('menu-open');
			 if (mobileOverlay) mobileOverlay.classList.remove('active');
			 if (menuBtn) menuBtn.classList.remove('active');
		 }
	 } catch(e) {}
 }
</script>
</head>
<body>
	<!-- 遮罩层（移动端菜单展开时使用） -->

	<!-- 头部 -->
	<div class="head">
		<!-- 汉堡菜单按钮（手机端显示） -->
		<div class="mobile-menu-btn" onclick="toggleLeftMenu()" title="菜单">
			<span class="hamburger"></span>
		</div>
		<div class="headL">
<%--			<img class="headLogo" src="images/banner88.png"/>--%>
		</div>
		<div class="headR">
		 <c:if test="${not empty login_admin }">
    <a href="javascript:adminlogout();"><span>退出</span></a>
    </c:if>
    <c:if test="${not empty login_student }">
    <a href="javascript:studentlogout();"><span>退出</span></a>
    </c:if>
		</div>
	</div>



    <div class="user">
    <span>
     <c:if test="${not empty login_admin }">
     欢迎您：${login_admin.adminName }！
     </c:if>
    <c:if test="${not empty login_student }">
    欢迎您： ${login_student.studentName }！
    <span id="unreadBadge" style="display:none;background:#FF5722;color:#fff;border-radius:10px;padding:1px 6px;font-size:12px;margin-left:5px;cursor:pointer;" onclick="goToMessages()" title="您有未读消息">0</span>
    </c:if>
    </span>
    </div>

<c:if test="${not empty login_student }">
<script type="text/javascript">
/* 获取未读消息数量 */
function fetchUnreadCount() {
    try {
        var xhr = new XMLHttpRequest();
        xhr.open('GET', 'student/messagecount.do', true);
        xhr.onreadystatechange = function() {
            if (xhr.readyState === 4 && xhr.status === 200) {
                var data = JSON.parse(xhr.responseText);
                var badge = document.getElementById('unreadBadge');
                if (badge && data.unreadCount > 0) {
                    badge.textContent = data.unreadCount;
                    badge.style.display = 'inline';
                }
            }
        };
        xhr.send();
    } catch(e) {}
}
function goToMessages() {
    try {
        var leftFrame = parent.document.getElementsByName('leftmenu')[0];
        if (leftFrame) {
            leftFrame.src = 'left.jsp';
        }
        var mainFrame = parent.document.getElementsByName('main')[0];
        if (mainFrame) {
            mainFrame.src = 'student/message/messageinfo.do?action=list';
        }
    } catch(e) {
        window.location.href = 'student/message/messageinfo.do?action=list';
    }
}
/* 页面加载时获取未读消息数 */
window.onload = function() {
    fetchUnreadCount();
    /* 每60秒刷新一次未读数 */
    setInterval(fetchUnreadCount, 60000);
};
</script>
</c:if>

</body>
</html>