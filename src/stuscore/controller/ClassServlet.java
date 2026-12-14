package stuscore.controller;

import stuscore.comm.Page;
import stuscore.comm.Params;
import stuscore.comm.Web;
import stuscore.model.Classroom;
import stuscore.service.ClassService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 班级信息请求控制器
 */
@WebServlet("/class")
public class ClassServlet extends HttpServlet
{
    private final ClassService classService = new ClassService();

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
     * 添加班级信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String college = Params.toStr(request.getParameter("college"));

        String grade = Params.toStr(request.getParameter("grade"));

        String classroomName = Params.toStr(request.getParameter("classroom"));

        if (college.isEmpty() || grade.isEmpty() || classroomName.isEmpty())
        {
            request.setAttribute("error", "学院、年级、班级均不能为空");

            request.getRequestDispatcher("/pages/class/add.jsp").forward(request, response);

            return;
        }

        if (classService.isExist(college, grade, classroomName))
        {
            request.setAttribute("error", "要添加的班级已存在");

            request.getRequestDispatcher("/pages/class/add.jsp").forward(request, response);

            return;
        }

        Classroom classroom = new Classroom();

        classroom.setCollege(college);
        classroom.setGrade(grade);
        classroom.setClassroom(classroomName);

        classService.add(classroom);

        Web.redirect(request, response, "/class?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改班级信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        String college = Params.toStr(request.getParameter("college"));

        String grade = Params.toStr(request.getParameter("grade"));

        String classroomName = Params.toStr(request.getParameter("classroom"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Classroom classroom = classService.getOne(id);

        if (classroom == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "班级不存在");

            return;
        }

        boolean changed = !college.equals(classroom.getCollege())
                || !grade.equals(classroom.getGrade())
                || !classroomName.equals(classroom.getClassroom());

        if (changed && classService.isExist(college, grade, classroomName))
        {
            request.setAttribute("classroom", classroom);

            request.setAttribute("error", "要修改的班级已存在");

            request.getRequestDispatcher("/pages/class/upd.jsp").forward(request, response);

            return;
        }

        classroom.setCollege(college);
        classroom.setGrade(grade);
        classroom.setClassroom(classroomName);

        classService.update(classroom);

        Web.redirect(request, response, "/class?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除班级信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Classroom classroom = classService.getOne(id);

        if (classroom == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "班级不存在");

            return;
        }

        String msg = classService.delete(classroom) ? "" : "&msg=busy";

        Web.redirect(request, response, "/class?action=page&pageIndex=1&pageSize=10" + msg);
    }

    /**
     * 获取指定班级信息
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Classroom classroom = classService.getOne(id);

        if (classroom == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "班级不存在");

            return;
        }

        request.setAttribute("classroom", classroom);

        request.getRequestDispatcher("/pages/class/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询班级信息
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
            page = classService.getPageClasses(pageIndex, pageSize);
        }
        else
        {
            page = classService.getPageClasses(pageIndex, pageSize, name);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/class/list.jsp").forward(request, response);
    }
}
