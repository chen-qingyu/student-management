package stuscore.controller;

import stuscore.comm.Page;
import stuscore.model.Subject;
import stuscore.service.EProjectService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 考试科目请求控制器
 */
@WebServlet("/project")
public class EProjectServlet extends HttpServlet
{
    private final EProjectService eProjectService = new EProjectService();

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
     * 添加考试科目信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String name = request.getParameter("name");
        String comm = request.getParameter("comm");

        if (isExit(name))
        {
            request.setAttribute("error", "要添加目信息已存在");

            request.getRequestDispatcher("/pages/project/add.jsp").forward(request, response);
        }
        else
        {
            Subject subject = new Subject();
            subject.setName(name);
            subject.setComm(comm);

            eProjectService.add(subject);

            response.sendRedirect("/stuscore/project?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 修改考试科目信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String comm = request.getParameter("comm");

        Subject subject = eProjectService.getOne(id);

        if (!name.equals(subject.getName()) && isExit(name))
        {
            request.setAttribute("error", "要修改信息已存在");

            request.getRequestDispatcher("/project?action=info&id=" + id).forward(request, response);
        }
        else
        {
            subject.setName(name);
            subject.setComm(comm);

            eProjectService.update(subject);

            response.sendRedirect("/stuscore/project?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 删除考试科目信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Subject subject = eProjectService.getOne(id);

        eProjectService.delete(subject);

        response.sendRedirect("/stuscore/project?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 获取指定考试科目信息
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Subject subject = eProjectService.getOne(id);

        request.setAttribute("project", subject);

        request.getRequestDispatcher("/pages/project/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询考试科目信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        String name = request.getParameter("name");

        Page page;

        if (name != null && !name.equals(""))
        {
            page = eProjectService.getPageEProjects(pageIndex, pageSize, name);
        }
        else
        {
            page = eProjectService.getPageEProjects(pageIndex, pageSize);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/project/list.jsp").forward(request, response);
    }

    /**
     * 检查考试科目信息是否存在
     */
    public boolean isExit(String name)
    {
        return eProjectService.isExitProjectByName(name);
    }
}
