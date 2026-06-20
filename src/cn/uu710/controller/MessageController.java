package cn.uu710.controller;

import cn.uu710.constant.Constants;
import cn.uu710.domain.AdminInfo;
import cn.uu710.domain.Message;
import cn.uu710.domain.StudentInfo;
import cn.uu710.service.MessageService;
import cn.uu710.service.StudentInfoService;
import cn.uu710.util.SessionUtil;
import cn.uu710.vo.PageVO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 管理员端消息管理Controller
 */
@WebServlet("/admin/message/messageinfo.do")
public class MessageController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private MessageService messageService = new MessageService();
    private StudentInfoService studentInfoService = new StudentInfoService();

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
            case "enter_add":
                enterAdd(request, response);
                break;
            case "add":
                addSave(request, response);
                break;
            case "delete":
                deleteById(request, response);
                break;
            case "read":
                readMessage(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    /**
     * 消息列表（分页）
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int page = 1;
        String strPage = request.getParameter("page");
        if (strPage != null && !strPage.equals("")) {
            page = Integer.valueOf(strPage);
        }
        PageVO<Message> pageVO = messageService.findAll(page, Constants.RECORD_OF_PAGE);
        request.setAttribute("page_vo", pageVO);
        request.getRequestDispatcher("/admin/message/message_list.jsp").forward(request, response);
    }

    /**
     * 进入添加消息页面
     */
    private void enterAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 获取所有学生列表，用于选择接收者
        List<StudentInfo> studentList = studentInfoService.getAllStudents();
        request.setAttribute("student_list", studentList);
        request.getRequestDispatcher("/admin/message/message_add.jsp").forward(request, response);
    }

    /**
     * 保存新消息
     */
    private void addSave(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String title = request.getParameter("title");
        String content = request.getParameter("content");
        String receiverStr = request.getParameter("receiver");
        String msgTypeStr = request.getParameter("msg_type");

        AdminInfo adminInfo = SessionUtil.getAdminInfoFromSession(request);

        Message message = new Message();
        message.setTitle(title);
        message.setContent(content);
        message.setSender(adminInfo.getId());
        message.setSenderName(adminInfo.getAdminName());
        message.setReceiver(receiverStr != null ? Integer.valueOf(receiverStr) : 0);
        message.setMsgType(msgTypeStr != null ? Integer.valueOf(msgTypeStr) : 1);

        int result = messageService.add(message);
        if (result > 0) {
            request.setAttribute("tip_info", "发送消息成功！");
        } else {
            request.setAttribute("tip_info", "发送消息失败！");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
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

    /**
     * 查看消息详情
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
        request.getRequestDispatcher("/admin/message/message_read.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        doGet(request, response);
    }
}
