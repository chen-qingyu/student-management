package stuscore.controller;

import stuscore.comm.Page;
import stuscore.model.Classroom;
import stuscore.service.GradeService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 年级信息请求控制器
 */
@WebServlet("/grade")
public class GradeServlet extends HttpServlet
{
    private final GradeService gradeService = new GradeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        switch (action)
        {
            case "info":
                descInfo(request, response);
                break;
            case "page":
                pageInfo(request, response);
                break;
            case "add":
                addInfo(request, response);
                break;
            case "upd":
                updInfo(request, response);
                break;
            case "del":
                delInfo(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }

    /**
     * 添加年级信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String name = request.getParameter("name");
        String comm = request.getParameter("comm");

        if (isExit(name))
        {
            request.setAttribute("error", "要添加的信息已存在");

            request.getRequestDispatcher("/pages/grade/add.jsp").forward(request, response);
        }
        else
        {
            Classroom classroom = new Classroom();
            classroom.setName(name);
            classroom.setComm(comm);

            gradeService.add(classroom);

            response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 修改年级信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String comm = request.getParameter("comm");

        Classroom classroom = gradeService.getOne(id);

        if (!name.equals(classroom.getName()) && isExit(name))
        {
            request.setAttribute("error", "要修改的信息已存在");

            request.getRequestDispatcher("/grade?action=info&id=" + id).forward(request, response);
        }
        else
        {
            classroom.setName(name);
            classroom.setComm(comm);

            gradeService.update(classroom);

            response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 删除年级信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Classroom classroom = gradeService.getOne(id);

        gradeService.delete(classroom);

        response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 获取指定年级信息
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Classroom classroom = gradeService.getOne(id);

        request.setAttribute("grade", classroom);

        request.getRequestDispatcher("/pages/grade/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询年级信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        String name = request.getParameter("name");

        Page page;
        if (name != null && !name.equals(""))
        {
            page = gradeService.getPageGrades(pageIndex, pageSize, name);
        }
        else
        {
            page = gradeService.getPageGrades(pageIndex, pageSize);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/grade/list.jsp").forward(request, response);
    }

    /**
     * 检查考试年级信息是否存在
     */
    public boolean isExit(String name)
    {
        return gradeService.isExitGrade(name);
    }
}
