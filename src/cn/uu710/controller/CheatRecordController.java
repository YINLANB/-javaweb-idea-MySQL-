package cn.uu710.controller;

import cn.uu710.domain.StudentAnswer;
import cn.uu710.service.StudentAnswerService;
import cn.uu710.vo.PageVO;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 管理端 - 作弊记录控制器
 */
@WebServlet("/admin/cheatrecord.do")
public class CheatRecordController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentAnswerService studentAnswerService = new StudentAnswerService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        switch (action) {
            case "list":
                list(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    /**
     * 显示作弊记录列表
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pageStr = request.getParameter("page");
        int page = 1;
        try {
            page = Integer.parseInt(pageStr);
        } catch (NumberFormatException e) {
            page = 1;
        }

        int recordOfPage = 10;
        PageVO<StudentAnswer> pageVO = studentAnswerService.searchCheatRecords(page, recordOfPage);

        request.setAttribute("pageVO", pageVO);
        request.getRequestDispatcher("/admin/answer/cheat_record.jsp").forward(request, response);
    }
}
