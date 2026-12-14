package stuscore.controller;

import stuscore.comm.Page;
import stuscore.comm.Params;
import stuscore.comm.Web;
import stuscore.model.Subject;
import stuscore.service.SubjectService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 考试科目请求控制器
 */
@WebServlet("/subject")
public class SubjectServlet extends HttpServlet
{
    private final SubjectService subjectService = new SubjectService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");

        String action = Params.toStr(request.getParameter("action"));

        switch (action)
        {
            case "info":
                descInfo(request, response);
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
            default:
                pageInfo(request, response);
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
        String name = Params.toStr(request.getParameter("name"));

        if (name.isEmpty())
        {
            request.setAttribute("error", "科目名称不能为空");

            request.getRequestDispatcher("/pages/subject/add.jsp").forward(request, response);

            return;
        }

        if (subjectService.isExist(name))
        {
            request.setAttribute("error", "要添加的科目已存在");

            request.getRequestDispatcher("/pages/subject/add.jsp").forward(request, response);

            return;
        }

        Subject subject = new Subject();

        subject.setName(name);

        subjectService.add(subject);

        Web.redirect(request, response, "/subject?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改考试科目信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        String name = Params.toStr(request.getParameter("name"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Subject subject = subjectService.getOne(id);

        if (subject == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "科目不存在");

            return;
        }

        if (name.isEmpty())
        {
            request.setAttribute("subject", subject);

            request.setAttribute("error", "科目名称不能为空");

            request.getRequestDispatcher("/pages/subject/upd.jsp").forward(request, response);

            return;
        }

        if (!name.equals(subject.getName()) && subjectService.isExist(name))
        {
            request.setAttribute("subject", subject);

            request.setAttribute("error", "要修改的科目已存在");

            request.getRequestDispatcher("/pages/subject/upd.jsp").forward(request, response);

            return;
        }

        subject.setName(name);

        subjectService.update(subject);

        Web.redirect(request, response, "/subject?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除考试科目信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Subject subject = subjectService.getOne(id);

        if (subject == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "科目不存在");

            return;
        }

        String msg = subjectService.delete(subject) ? "" : "&msg=busy";

        Web.redirect(request, response, "/subject?action=page&pageIndex=1&pageSize=10" + msg);
    }

    /**
     * 获取指定考试科目信息
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Subject subject = subjectService.getOne(id);

        if (subject == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "科目不存在");

            return;
        }

        request.setAttribute("subject", subject);

        request.getRequestDispatcher("/pages/subject/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询考试科目信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int pageIndex = Params.toInt(request.getParameter("pageIndex"), 1);

        int pageSize = Params.toInt(request.getParameter("pageSize"), 10);

        if (pageIndex < 1)
        {
            pageIndex = 1;
        }

        if (pageSize < 1 || pageSize > 100)
        {
            pageSize = 10;
        }

        String name = Params.toStr(request.getParameter("name"));

        Page page;

        if (name.isEmpty())
        {
            page = subjectService.getPageSubjects(pageIndex, pageSize);
        }
        else
        {
            page = subjectService.getPageSubjects(pageIndex, pageSize, name);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/subject/list.jsp").forward(request, response);
    }
}
