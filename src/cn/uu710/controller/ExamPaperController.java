package cn.uu710.controller;

import cn.uu710.domain.ExamPaper;
import cn.uu710.service.ExamPaperService;
import cn.uu710.service.QuestionCategoryService;
import cn.uu710.vo.PageVO;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 试卷管理 Controller
 */
@WebServlet("/admin/exampaper/exampaperinfo.do")
public class ExamPaperController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ExamPaperService examPaperService = new ExamPaperService();
    private QuestionCategoryService categoryService = new QuestionCategoryService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "search";
        }
        switch (action) {
            case "search":
                search(request, response);
                break;
            case "enter_add":
                enterAdd(request, response);
                break;
            case "add":
                add(request, response);
                break;
            case "enter_update":
                enterUpdate(request, response);
                break;
            case "update":
                update(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
            case "generate":
                generate(request, response);
                break;
            case "regenerate":
                regenerate(request, response);
                break;
            case "list_for_student":
                listForStudent(request, response);
                break;
            case "count_questions":
                countQuestions(request, response);
                break;
        }
    }

    /**
     * 分页查询试卷列表
     */
    private void search(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int page = 1;
        String strPage = request.getParameter("page");
        if (strPage != null && !strPage.isEmpty()) {
            page = Integer.parseInt(strPage);
        }
        int recordOfPage = 10;
        PageVO<ExamPaper> pageVO = examPaperService.search(page, recordOfPage);
        request.setAttribute("page_vo", pageVO);
        request.getRequestDispatcher("/admin/paper/exam_paper_list.jsp").forward(request, response);
    }

    /**
     * 进入添加试卷页面
     */
    private void enterAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("category_list", categoryService.findAll());
        request.getRequestDispatcher("/admin/paper/exam_paper_add.jsp").forward(request, response);
    }

    /**
     * 添加试卷（手动创建，不含随机抽题）
     */
    private void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        ExamPaper paper = parseExamPaper(request);
        int result = examPaperService.add(paper);
        if (result > 0) {
            request.setAttribute("tip_info", "创建试卷成功");
        } else {
            request.setAttribute("tip_info", "创建试卷失败");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 进入编辑试卷页面
     */
    private void enterUpdate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        ExamPaper paper = examPaperService.getById(id);
        request.setAttribute("exam_paper", paper);
        request.setAttribute("category_list", categoryService.findAll());
        request.getRequestDispatcher("/admin/paper/exam_paper_edit.jsp").forward(request, response);
    }

    /**
     * 修改试卷
     */
    private void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        ExamPaper paper = parseExamPaper(request);
        paper.setId(Integer.parseInt(request.getParameter("id")));
        int result = examPaperService.update(paper);
        if (result > 0) {
            request.setAttribute("tip_info", "修改试卷成功");
        } else {
            request.setAttribute("tip_info", "修改试卷失败");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 删除试卷
     */
    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        int result = examPaperService.delete(id);
        if (result > 0) {
            request.setAttribute("tip_info", "删除试卷成功");
        } else {
            request.setAttribute("tip_info", "删除试卷失败");
        }
        request.getRequestDispatcher("exampaperinfo.do?action=search&page=1").forward(request, response);
    }

    /**
     * 随机组卷
     */
    private void generate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        ExamPaper paper = parseExamPaper(request);
        boolean success = examPaperService.generateRandomPaper(paper);
        if (success) {
            request.setAttribute("tip_info", "随机组卷成功！已从题库中随机抽取 " + paper.getQuestionCount() + " 道题目，总分 " + paper.getTotalScore() + " 分");
        } else {
            request.setAttribute("tip_info", "随机组卷失败！题库中符合条件的题目数量不足，请调整筛选条件或先添加更多题目");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 重新生成随机题目
     */
    private void regenerate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = examPaperService.regeneratePaper(id);
        if (success) {
            request.setAttribute("tip_info", "重新组卷成功！");
        } else {
            request.setAttribute("tip_info", "重新组卷失败！题库中符合条件的题目数量不足");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 学生端查看试卷列表
     */
    private void listForStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        java.util.List<ExamPaper> list = examPaperService.findAllAvailable();
        request.setAttribute("exam_paper_list", list);
        request.getRequestDispatcher("/student/exam_list.jsp").forward(request, response);
    }

    /**
     * AJAX查询可用题目数量
     */
    private void countQuestions(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoryIdStr = request.getParameter("category_id");
        String difficulty = request.getParameter("difficulty");
        Integer categoryId = null;
        if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
            categoryId = Integer.parseInt(categoryIdStr);
        }
        int count = examPaperService.countCandidateQuestions(categoryId, difficulty);
        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().write(String.valueOf(count));
    }

    /**
     * 从请求中解析试卷参数
     */
    private ExamPaper parseExamPaper(HttpServletRequest request) {
        String paperName = request.getParameter("paper_name");
        String questionCountStr = request.getParameter("question_count");
        String totalScoreStr = request.getParameter("total_score");
        String timeLimitStr = request.getParameter("time_limit");
        String difficultyLevel = request.getParameter("difficulty_level");
        String categoryIdStr = request.getParameter("category_id");

        ExamPaper paper = new ExamPaper();
        paper.setPaperName(paperName);
        if (questionCountStr != null && !questionCountStr.isEmpty()) {
            paper.setQuestionCount(Integer.parseInt(questionCountStr));
        } else {
            paper.setQuestionCount(10);
        }
        if (totalScoreStr != null && !totalScoreStr.isEmpty()) {
            paper.setTotalScore(Integer.parseInt(totalScoreStr));
        } else {
            paper.setTotalScore(100);
        }
        if (timeLimitStr != null && !timeLimitStr.isEmpty()) {
            paper.setTimeLimit(Integer.parseInt(timeLimitStr));
        } else {
            paper.setTimeLimit(90);
        }
        if (difficultyLevel != null && !difficultyLevel.isEmpty()) {
            paper.setDifficultyLevel(difficultyLevel);
        }
        if (categoryIdStr != null && !categoryIdStr.isEmpty()) {
            paper.setCategoryId(Integer.parseInt(categoryIdStr));
        }
        return paper;
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        doGet(request, response);
    }
}
