package cn.uu710.controller;

import cn.uu710.domain.ExamPaper;
import cn.uu710.domain.PaperInfo;
import cn.uu710.domain.StudentInfo;
import cn.uu710.service.ExamPaperService;
import cn.uu710.service.PaperInfoService;
import cn.uu710.service.StudentAnswerService;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;




@WebServlet("/student/exam.do")
public class ExamController extends HttpServlet {
	private StudentAnswerService studentAnswerService=new StudentAnswerService();
	private PaperInfoService paperInfoService=new PaperInfoService();
	private ExamPaperService examPaperService=new ExamPaperService();

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//从session获取学员信息
		StudentInfo studentInfo=(StudentInfo) request.getSession().getAttribute("login_student");
		//判断学员是否答过题
		boolean exist=studentAnswerService.existByStudentNum(studentInfo.getStudentNum());
		if(exist){
			request.setAttribute("tip_info", "您已经参与过测试，不允许重复测试");
			request.getRequestDispatcher("/main.jsp").forward(request, response);
			return;
		}

		// 获取动作参数
		String action = request.getParameter("action");

		if ("start".equals(action)) {
			// 新流程：从指定试卷开始考试
			String paperIdStr = request.getParameter("paper_id");
			if (paperIdStr != null && !paperIdStr.isEmpty()) {
				int paperId = Integer.parseInt(paperIdStr);

				// 从exam_paper加载题目
				List<PaperInfo> questionList = examPaperService.getQuestionsByPaperId(paperId);

				if (questionList == null || questionList.isEmpty()) {
					request.setAttribute("tip_info", "该试卷暂无题目，无法开始考试");
					request.getRequestDispatcher("/result.jsp").forward(request, response);
					return;
				}

				// 加载每道题的选项信息
				cn.uu710.dao.OptionInfoDao optionDao = new cn.uu710.dao.OptionInfoDao();
				for (PaperInfo paperInfo : questionList) {
					try {
						List<cn.uu710.domain.OptionInfo> optionList =
							optionDao.getByQuestionNum(paperInfo.getQuestionNum());
						paperInfo.setOptionList(optionList);
					} catch (java.sql.SQLException e) {
						e.printStackTrace();
					}
				}

				// 获取试卷配置信息
				ExamPaper examPaper = examPaperService.getById(paperId);

				request.setAttribute("paper_list", questionList);
				request.getSession().setAttribute("current_exam_paper_id", paperId);

				// 存储试卷总分和名称到session（供成绩记录使用）
				if (examPaper != null) {
					request.getSession().setAttribute("exam_total_score", examPaper.getTotalScore());
					request.getSession().setAttribute("exam_name", examPaper.getPaperName());
				}

				// 记录考试开始时间（毫秒）
				long startTime = System.currentTimeMillis();
				request.getSession().setAttribute("exam_start_time", startTime);

				// 从试卷配置获取考试时长
				int timeLimit = 90;
				if (examPaper != null) {
					timeLimit = examPaper.getTimeLimit();
				}
				request.getSession().setAttribute("exam_time_limit", timeLimit);
				request.getRequestDispatcher("/student/index.jsp").forward(request, response);
				return;
			}
		}

		// 默认流程（兼容旧流程）：直接从paper_info加载所有题目
		List<PaperInfo> list=paperInfoService.findAll();
		// 为每道题加载选项信息
		cn.uu710.dao.OptionInfoDao optionDao2 = new cn.uu710.dao.OptionInfoDao();
		for (PaperInfo paperInfo : list) {
			try {
				List<cn.uu710.domain.OptionInfo> optionList =
					optionDao2.getByQuestionNum(paperInfo.getQuestionNum());
				paperInfo.setOptionList(optionList);
			} catch (java.sql.SQLException e) {
				e.printStackTrace();
			}
		}
		request.setAttribute("paper_list", list);
		// 计算试卷总分并存储到session（供成绩记录使用）
		int defaultTotalScore = 0;
		for (PaperInfo p : list) {
			defaultTotalScore += p.getQuestionScore();
		}
		request.getSession().setAttribute("exam_total_score", defaultTotalScore);
		request.getSession().setAttribute("exam_name", "综合测试");
		//记录考试开始时间（毫秒）
		long startTime = System.currentTimeMillis();
		request.getSession().setAttribute("exam_start_time", startTime);
		//从第一道题获取考试时长（所有题目的time_limit相同）
		int timeLimit = 90;
		if (list != null && list.size() > 0) {
			timeLimit = list.get(0).getTimeLimit();
		}
		request.getSession().setAttribute("exam_time_limit", timeLimit);
		request.getRequestDispatcher("/student/index.jsp").forward(request, response);

	}

}

