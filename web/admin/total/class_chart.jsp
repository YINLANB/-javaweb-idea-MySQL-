<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="cn.uu710.util.*, java.io.*,java.nio.charset.*"%>
<%
ClassChartUtil util=new ClassChartUtil();
	String filename = util.generatePieChart(session,
			new PrintWriter(out));
	String graphURL = request.getContextPath()
			+ "/DisplayChart?filename=" + filename;
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=2.0, user-scalable=yes" />
<title>班级统计图</title>
<style>
img { max-width: 100%; height: auto; }
</style>
</head>
<body leftmargin=10 topmargin=10>
<br/>
<br/>
<br/>
<div align="center">

	<img src="<%=graphURL%>" style="max-width:100%;height:auto;" border=0>
	</div>
</body>
</html>