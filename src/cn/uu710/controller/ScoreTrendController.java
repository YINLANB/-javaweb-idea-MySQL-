package cn.uu710.controller;

import cn.uu710.domain.ScoreHistory;
import cn.uu710.domain.StudentInfo;
import cn.uu710.service.ScoreHistoryService;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 成绩趋势图 Controller
 */
@WebServlet("/student/scoretrend/scoretrendinfo.do")
public class ScoreTrendController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ScoreHistoryService scoreHistoryService = new ScoreHistoryService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        // 获取当前登录学生信息
        StudentInfo studentInfo = (StudentInfo) request.getSession().getAttribute("login_student");
        if (studentInfo == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int studentNum = studentInfo.getStudentNum();
        String action = request.getParameter("action");

        if ("getTrendData".equals(action)) {
            // 返回JSON数据供ECharts使用
            returnTrendDataJson(request, response, studentNum);
        } else {
            // 默认：转发到趋势图页面
            int recordCount = scoreHistoryService.getRecordCount(studentNum);
            request.setAttribute("record_count", recordCount);
            request.setAttribute("student_name", studentInfo.getStudentName());
            request.getRequestDispatcher("/student/score_trend/score_trend.jsp").forward(request, response);
        }
    }

    /**
     * 返回成绩趋势的JSON数据
     */
    private void returnTrendDataJson(HttpServletRequest request, HttpServletResponse response,
                                      int studentNum) throws IOException {
        response.setContentType("application/json;charset=utf-8");
        PrintWriter out = response.getWriter();

        List<ScoreHistory> trendList = scoreHistoryService.getScoreTrend(studentNum);

        if (trendList == null || trendList.isEmpty()) {
            out.print("{\"hasData\":false,\"dates\":[],\"scores\":[],\"totalScores\":[],\"names\":[]}");
            out.flush();
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        List<String> dates = new ArrayList<>();
        List<Integer> scores = new ArrayList<>();
        List<Integer> totalScores = new ArrayList<>();
        List<String> names = new ArrayList<>();

        for (ScoreHistory sh : trendList) {
            dates.add(sh.getExamTime() != null ? sdf.format(sh.getExamTime()) : "未知");
            scores.add(sh.getScore());
            totalScores.add(sh.getTotalScore());
            names.add(sh.getExamName() != null ? sh.getExamName() : "未命名考试");
        }

        StringBuilder json = new StringBuilder();
        json.append("{\"hasData\":true,");
        json.append("\"dates\":").append(toJsonArray(dates)).append(",");
        json.append("\"scores\":").append(toJsonIntArray(scores)).append(",");
        json.append("\"totalScores\":").append(toJsonIntArray(totalScores)).append(",");
        json.append("\"names\":").append(toJsonArray(names));
        json.append("}");

        out.print(json.toString());
        out.flush();
    }

    /**
     * 将字符串列表转为JSON数组
     */
    private String toJsonArray(List<String> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append("\"").append(escapeJson(list.get(i))).append("\"");
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * 将整数列表转为JSON数组
     */
    private String toJsonIntArray(List<Integer> list) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * 转义JSON字符串中的特殊字符
     */
    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
