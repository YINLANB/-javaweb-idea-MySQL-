package cn.uu710.controller;

import cn.uu710.domain.StudentInfo;
import cn.uu710.service.MessageService;
import cn.uu710.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 获取未读消息数量（AJAX接口）
 */
@WebServlet("/student/messagecount.do")
public class MessageCountController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MessageService messageService = new MessageService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=utf-8");
        response.setCharacterEncoding("utf-8");
        PrintWriter out = response.getWriter();

        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);
        if (studentInfo != null) {
            int unreadCount = messageService.getUnreadCount(studentInfo.getId());
            out.print("{\"unreadCount\":" + unreadCount + "}");
        } else {
            out.print("{\"unreadCount\":0}");
        }
        out.flush();
        out.close();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
