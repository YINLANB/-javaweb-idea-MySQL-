package cn.uu710.controller;

import cn.uu710.constant.Constants;
import cn.uu710.domain.Message;
import cn.uu710.domain.StudentInfo;
import cn.uu710.service.MessageService;
import cn.uu710.util.SessionUtil;
import cn.uu710.vo.PageVO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 学生端消息Controller
 */
@WebServlet("/student/message/messageinfo.do")
public class StudentMessageController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MessageService messageService = new MessageService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }
        switch (action) {
            case "list":
                list(request, response);
                break;
            case "read":
                readMessage(request, response);
                break;
            case "delete":
                deleteById(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    /**
     * 学生消息列表（分页）
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);
        int page = 1;
        String strPage = request.getParameter("page");
        if (strPage != null && !strPage.equals("")) {
            page = Integer.valueOf(strPage);
        }
        PageVO<Message> pageVO = messageService.findByReceiver(studentInfo.getId(), page, Constants.RECORD_OF_PAGE);
        request.setAttribute("page_vo", pageVO);
        request.getRequestDispatcher("/student/message/message_list.jsp").forward(request, response);
    }

    /**
     * 查看消息详情并标记已读
     */
    private void readMessage(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String strId = request.getParameter("id");
        Message message = messageService.getById(Integer.parseInt(strId));
        // 标记为已读
        if (message != null && message.getIsRead() == 0) {
            messageService.markAsRead(message.getId());
        }
        request.setAttribute("message", message);
        request.getRequestDispatcher("/student/message/message_read.jsp").forward(request, response);
    }

    /**
     * 删除消息（逻辑删除）
     */
    private void deleteById(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String strId = request.getParameter("id");
        int result = messageService.delete(Integer.parseInt(strId));
        if (result > 0) {
            request.setAttribute("tip_info", "删除消息成功！");
        } else {
            request.setAttribute("tip_info", "删除消息失败！");
        }
        request.getRequestDispatcher("messageinfo.do?action=list").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        doGet(request, response);
    }
}
