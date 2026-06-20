package cn.uu710.controller;

import cn.uu710.domain.StudentInfo;
import cn.uu710.service.StudentAnswerService;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 防作弊控制器
 * 处理学生端切屏检测等防作弊请求
 */
@WebServlet("/student/antischeat.do")
public class AntiCheatController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentAnswerService studentAnswerService = new StudentAnswerService();

    // 作弊标记阈值：切屏次数 >= 此值则标记为疑似作弊
    private static final int CHEAT_THRESHOLD = 3;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=UTF-8");

        HttpSession session = request.getSession();
        StudentInfo studentInfo = (StudentInfo) session.getAttribute("login_student");

        PrintWriter out = response.getWriter();

        if (studentInfo == null) {
            out.print("{\"success\":false,\"message\":\"未登录\"}");
            return;
        }

        String action = request.getParameter("action");
        if (action == null || action.isEmpty()) {
            out.print("{\"success\":false,\"message\":\"参数错误\"}");
            return;
        }

        int studentNum = studentInfo.getStudentNum();

        if ("switch".equals(action)) {
            // 切屏检测
            String countStr = request.getParameter("count");
            int switchCount = 0;
            try {
                switchCount = Integer.parseInt(countStr);
            } catch (NumberFormatException e) {
                switchCount = 1;
            }

            // 根据切屏次数判断是否标记为疑似作弊
            int cheatFlag = (switchCount >= CHEAT_THRESHOLD) ? 1 : 0;

            // 更新数据库
            boolean result = studentAnswerService.updateCheatInfo(studentNum, switchCount, cheatFlag);

            if (result) {
                String msg = cheatFlag == 1 ?
                    "检测到多次切屏，考试已被标记为疑似作弊" : "切屏已记录";
                out.print("{\"success\":true,\"message\":\"" + msg
                        + "\",\"switchCount\":" + switchCount
                        + ",\"cheatFlag\":" + cheatFlag + "}");
            } else {
                out.print("{\"success\":false,\"message\":\"记录失败\"}");
            }
        } else {
            out.print("{\"success\":false,\"message\":\"未知操作\"}");
        }

        out.flush();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
