package cn.uu710.controller;

import cn.uu710.dao.PaperInfoDao;
import cn.uu710.domain.Discussion;
import cn.uu710.domain.PaperInfo;
import cn.uu710.domain.StudentInfo;
import cn.uu710.service.DiscussionService;
import cn.uu710.util.ConnUtil;
import cn.uu710.util.SessionUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生端讨论区Controller
 */
@WebServlet("/student/discussion/discussioninfo.do")
public class DiscussionController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private DiscussionService discussionService = new DiscussionService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "home";
        }
        switch (action) {
            case "home":
                home(request, response);
                break;
            case "list":
                list(request, response);
                break;
            case "add":
                add(request, response);
                break;
            case "reply":
                reply(request, response);
                break;
            case "delete":
                deleteById(request, response);
                break;
            default:
                home(request, response);
                break;
        }
    }

    /**
     * 讨论区首页：列出所有题目及对应的评论数量
     */
    private void home(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            PaperInfoDao paperInfoDao = new PaperInfoDao();
            List<PaperInfo> questionList = paperInfoDao.findAll();

            // 为每道题获取评论数量
            List<Map<String, Object>> questionWithCount = new ArrayList<>();
            for (PaperInfo paper : questionList) {
                Map<String, Object> item = new HashMap<>();
                item.put("questionNum", paper.getQuestionNum());
                item.put("questionContent", paper.getQuestionContent());
                item.put("questionScore", paper.getQuestionScore());
                int count = discussionService.getRecordCount(paper.getQuestionNum());
                item.put("discussionCount", count);
                questionWithCount.add(item);
            }
            request.setAttribute("questionList", questionWithCount);
            request.getRequestDispatcher("/student/discussion/discussion_home.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("tip_info", "加载讨论区失败！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
        } finally {
            ConnUtil.closeConn();
        }
    }

    /**
     * 查看某题的讨论列表
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String questionNumIdStr = request.getParameter("question_num_id");
        if (questionNumIdStr == null || questionNumIdStr.isEmpty()) {
            request.setAttribute("tip_info", "缺少题目参数！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }
        int questionNumId = Integer.parseInt(questionNumIdStr);

        // 获取评论树形结构
        List<Discussion> discussionTree = discussionService.getDiscussionTree(questionNumId);
        int recordCount = discussionService.getRecordCount(questionNumId);

        // 获取当前登录学生信息
        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);

        request.setAttribute("discussionTree", discussionTree);
        request.setAttribute("recordCount", recordCount);
        request.setAttribute("questionNumId", questionNumId);
        request.setAttribute("current_student_num", studentInfo.getStudentNum());
        request.getRequestDispatcher("/student/discussion/discussion_list.jsp").forward(request, response);
    }

    /**
     * 发表评论（顶级评论）
     */
    private void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String questionNumIdStr = request.getParameter("question_num_id");
        String content = request.getParameter("content");

        if (questionNumIdStr == null || content == null || content.trim().isEmpty()) {
            request.setAttribute("tip_info", "评论内容不能为空！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }

        int questionNumId = Integer.parseInt(questionNumIdStr);
        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);

        Discussion discussion = new Discussion();
        discussion.setQuestionNumId(questionNumId);
        discussion.setStudentNum(studentInfo.getStudentNum());
        discussion.setStudentName(studentInfo.getStudentName());
        discussion.setContent(content.trim());
        discussion.setParentId(0);

        int result = discussionService.add(discussion);
        if (result > 0) {
            // 发表成功，跳转回讨论列表
            response.sendRedirect("discussioninfo.do?action=list&question_num_id=" + questionNumId);
        } else {
            request.setAttribute("tip_info", "发表评论失败！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
        }
    }

    /**
     * 回复评论
     */
    private void reply(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        String questionNumIdStr = request.getParameter("question_num_id");
        String parentIdStr = request.getParameter("parent_id");
        String content = request.getParameter("content");

        if (questionNumIdStr == null || parentIdStr == null || content == null || content.trim().isEmpty()) {
            request.setAttribute("tip_info", "回复内容不能为空！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }

        int questionNumId = Integer.parseInt(questionNumIdStr);
        int parentId = Integer.parseInt(parentIdStr);
        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);

        Discussion discussion = new Discussion();
        discussion.setQuestionNumId(questionNumId);
        discussion.setStudentNum(studentInfo.getStudentNum());
        discussion.setStudentName(studentInfo.getStudentName());
        discussion.setContent(content.trim());
        discussion.setParentId(parentId);

        int result = discussionService.add(discussion);
        if (result > 0) {
            response.sendRedirect("discussioninfo.do?action=list&question_num_id=" + questionNumId);
        } else {
            request.setAttribute("tip_info", "回复失败！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
        }
    }

    /**
     * 删除评论（逻辑删除，仅能删除自己的评论）
     */
    private void deleteById(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String questionNumIdStr = request.getParameter("question_num_id");

        if (idStr == null || questionNumIdStr == null) {
            request.setAttribute("tip_info", "参数错误！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }

        int id = Integer.parseInt(idStr);
        int questionNumId = Integer.parseInt(questionNumIdStr);

        // 校验是否为当前登录学生的评论
        StudentInfo studentInfo = SessionUtil.getStudentInfoFromSession(request);
        Discussion discussion = discussionService.getById(id);
        if (discussion == null) {
            request.setAttribute("tip_info", "评论不存在！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }
        if (!discussion.getStudentNum().equals(studentInfo.getStudentNum())) {
            request.setAttribute("tip_info", "您只能删除自己的评论！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }

        int result = discussionService.delete(id);
        if (result > 0) {
            response.sendRedirect("discussioninfo.do?action=list&question_num_id=" + questionNumId);
        } else {
            request.setAttribute("tip_info", "删除评论失败！");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        doGet(request, response);
    }
}
