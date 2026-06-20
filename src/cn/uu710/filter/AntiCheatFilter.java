package cn.uu710.filter;

import cn.uu710.domain.StudentInfo;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * 防作弊过滤器
 * 拦截学生考试和答题请求，检测异常行为
 */
@WebFilter(filterName="antiCheatFilter", urlPatterns={"/student/exam.do", "/student/answer.do"})
public class AntiCheatFilter implements Filter {

    @Override
    public void init(FilterConfig fConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpSession session = httpRequest.getSession();

        StudentInfo studentInfo = (StudentInfo) session.getAttribute("login_student");
        if (studentInfo == null) {
            chain.doFilter(request, response);
            return;
        }

        // 检查是否在考试进行中
        Object examStartTime = session.getAttribute("exam_start_time");
        if (examStartTime != null) {
            // 考试进行中，记录请求时间用于检测异常快速提交
            Object lastRequestTime = session.getAttribute("last_request_time");
            if (lastRequestTime != null) {
                long lastTime = (Long) lastRequestTime;
                long currentTime = System.currentTimeMillis();
                long interval = currentTime - lastTime;

                // 检测异常快速的连续请求（间隔小于1秒可能为自动化工具）
                if (interval < 1000 && "answer.do".equals(getServletPath(httpRequest))) {
                    System.out.println("[AntiCheat] 检测到异常快速请求，学生: "
                            + studentInfo.getStudentNum() + ", 间隔: " + interval + "ms");
                }
            }
            session.setAttribute("last_request_time", System.currentTimeMillis());
        }

        chain.doFilter(request, response);
    }

    /**
     * 获取请求的Servlet路径
     */
    private String getServletPath(HttpServletRequest request) {
        String path = request.getServletPath();
        if (path == null || path.isEmpty()) {
            path = request.getRequestURI();
            String contextPath = request.getContextPath();
            if (contextPath != null && !contextPath.isEmpty()) {
                path = path.substring(contextPath.length());
            }
        }
        return path;
    }

    @Override
    public void destroy() {
    }
}
