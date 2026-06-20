package cn.uu710.controller;

import cn.uu710.domain.QuestionCategory;
import cn.uu710.service.QuestionCategoryService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 题目分类 Controller
 */
@WebServlet("/admin/category/categoryinfo.do")
public class QuestionCategoryController extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private QuestionCategoryService service = new QuestionCategoryService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "list":
                list(request, response);
                break;
            case "add":
                add(request, response);
                break;
            case "enter_add":
                enterAdd(request, response);
                break;
            case "update":
                update(request, response);
                break;
            case "enter_update":
                enterUpdate(request, response);
                break;
            case "delete":
                delete(request, response);
                break;
            default:
                list(request, response);
                break;
        }
    }

    /**
     * 分类列表
     */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<QuestionCategory> list = service.findAll();
        request.setAttribute("category_list", list);
        request.getRequestDispatcher("/admin/category/category_list.jsp")
                .forward(request, response);
    }

    /**
     * 进入添加页面
     */
    private void enterAdd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 获取所有分类列表，用于选择父分类
        List<QuestionCategory> list = service.findAll();
        request.setAttribute("category_list", list);
        request.getRequestDispatcher("/admin/category/category_add.jsp")
                .forward(request, response);
    }

    /**
     * 添加分类
     */
    private void add(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoryName = request.getParameter("category_name");
        String parentIdStr = request.getParameter("parent_id");
        String sortOrderStr = request.getParameter("sort_order");

        QuestionCategory category = new QuestionCategory();
        category.setCategoryName(categoryName);
        category.setParentId(parentIdStr != null && !parentIdStr.isEmpty() ? Integer.parseInt(parentIdStr) : 0);
        category.setSortOrder(sortOrderStr != null && !sortOrderStr.isEmpty() ? Integer.parseInt(sortOrderStr) : 0);

        int result = service.add(category);
        if (result > 0) {
            request.setAttribute("tip_info", "添加分类成功！");
        } else {
            request.setAttribute("tip_info", "添加分类失败！");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 进入编辑页面
     */
    private void enterUpdate(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String strId = request.getParameter("id");
        QuestionCategory category = service.getById(Integer.parseInt(strId));
        request.setAttribute("category_info", category);

        // 获取所有分类列表，用于选择父分类（排除自身及其子分类）
        List<QuestionCategory> list = service.findAll();
        request.setAttribute("category_list", list);
        request.getRequestDispatcher("/admin/category/category_edit.jsp")
                .forward(request, response);
    }

    /**
     * 修改分类
     */
    private void update(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String strId = request.getParameter("id");
        String categoryName = request.getParameter("category_name");
        String parentIdStr = request.getParameter("parent_id");
        String sortOrderStr = request.getParameter("sort_order");

        QuestionCategory category = new QuestionCategory();
        category.setId(Integer.parseInt(strId));
        category.setCategoryName(categoryName);
        category.setParentId(parentIdStr != null && !parentIdStr.isEmpty() ? Integer.parseInt(parentIdStr) : 0);
        category.setSortOrder(sortOrderStr != null && !sortOrderStr.isEmpty() ? Integer.parseInt(sortOrderStr) : 0);

        int result = service.update(category);
        if (result > 0) {
            request.setAttribute("tip_info", "修改分类成功！");
        } else {
            request.setAttribute("tip_info", "修改分类失败！");
        }
        request.getRequestDispatcher("/result.jsp").forward(request, response);
    }

    /**
     * 删除分类
     */
    private void delete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String strId = request.getParameter("id");
        int result = service.delete(Integer.parseInt(strId));
        if (result > 0) {
            request.setAttribute("tip_info", "删除分类成功！");
        } else {
            request.setAttribute("tip_info", "删除分类失败！");
        }
        request.getRequestDispatcher("categoryinfo.do?action=list").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        doGet(request, response);
    }
}
