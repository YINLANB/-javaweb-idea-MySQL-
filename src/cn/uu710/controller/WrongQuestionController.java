package cn.uu710.controller;

import cn.uu710.domain.PaperInfo;
import cn.uu710.domain.StudentInfo;
import cn.uu710.domain.WrongQuestion;
import cn.uu710.service.PaperInfoService;
import cn.uu710.service.WrongQuestionService;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/student/wrongquestion/wrongquestioninfo.do")
public class WrongQuestionController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private WrongQuestionService service = new WrongQuestionService();
    private PaperInfoService paperInfoService = new PaperInfoService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }
        switch (action) {
            case "list":
                list(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
            case "review":
                review(request, response);
                break;
            case "submit_review":
                submitReview(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    /**
     * 查看错题列表
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StudentInfo studentInfo = (StudentInfo) request.getSession().getAttribute("login_student");
        if (studentInfo == null) {
            request.setAttribute("tip_info", "请先登录");
            request.getRequestDispatcher("/student_login.jsp").forward(request, response);
            return;
        }
        int studentNum = studentInfo.getStudentNum();
        List<WrongQuestion> wrongList = service.findByStudentNum(studentNum);
        int recordCount = service.getRecordCount(studentNum);
        request.setAttribute("wrong_list", wrongList);
        request.setAttribute("record_count", recordCount);
        request.getRequestDispatcher("/student/wrong_question/wrong_question_list.jsp").forward(request, response);
    }

    /**
     * 删除错题（逻辑删除）
     */
    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        int result = service.delete(id);
        if (result > 0) {
            request.setAttribute("tip_info", "删除成功");
        } else {
            request.setAttribute("tip_info", "删除失败");
        }
        // 返回错题列表
        list(request, response);
    }

    /**
     * 错题重做页面
     */
    private void review(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        StudentInfo studentInfo = (StudentInfo) request.getSession().getAttribute("login_student");
        if (studentInfo == null) {
            request.setAttribute("tip_info", "请先登录");
            request.getRequestDispatcher("/student_login.jsp").forward(request, response);
            return;
        }
        int wrongId = Integer.parseInt(request.getParameter("id"));
        WrongQuestion wrongQuestion = service.getById(wrongId);
        if (wrongQuestion == null) {
            request.setAttribute("tip_info", "错题记录不存在");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }
        // 获取题目信息
        PaperInfo paperInfo = paperInfoService.getByQuestionNumId(wrongQuestion.getQuestionNumId());
        if (paperInfo == null) {
            request.setAttribute("tip_info", "题目不存在");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }
        request.setAttribute("wrong_question", wrongQuestion);
        request.setAttribute("paper_info", paperInfo);
        request.getRequestDispatcher("/student/wrong_question/wrong_question_review.jsp").forward(request, response);
    }

    /**
     * 提交错题重做答案
     */
    private void submitReview(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        StudentInfo studentInfo = (StudentInfo) request.getSession().getAttribute("login_student");
        if (studentInfo == null) {
            request.setAttribute("tip_info", "请先登录");
            request.getRequestDispatcher("/student_login.jsp").forward(request, response);
            return;
        }
        int wrongId = Integer.parseInt(request.getParameter("wrong_id"));
        String studentAnswer = request.getParameter("student_answer");
        WrongQuestion wrongQuestion = service.getById(wrongId);
        if (wrongQuestion == null) {
            request.setAttribute("tip_info", "错题记录不存在");
            request.getRequestDispatcher("/result.jsp").forward(request, response);
            return;
        }
        // 获取正确答案
        PaperInfo paperInfo = paperInfoService.getByQuestionNumId(wrongQuestion.getQuestionNumId());
        String correctAnswer = paperInfo.getQuestionAnswer();
        // 更新错题记录中的学生答案
        wrongQuestion.setStudentAnswer(studentAnswer);
        wrongQuestion.setCorrectAnswer(correctAnswer);
        service.update(wrongQuestion);
        // 如果答对了，从错题本中移除
        if (studentAnswer.equals(correctAnswer)) {
            service.delete(wrongId);
            request.setAttribute("tip_info", "回答正确！已从错题本中移除");
        } else {
            request.setAttribute("tip_info", "回答错误，请继续加油！");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
