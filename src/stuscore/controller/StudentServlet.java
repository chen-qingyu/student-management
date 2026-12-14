package stuscore.controller;

import stuscore.comm.Page;
import stuscore.comm.Params;
import stuscore.comm.Web;
import stuscore.model.Classroom;
import stuscore.model.Student;
import stuscore.service.ClassService;
import stuscore.service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 学生信息请求控制器
 */
@WebServlet("/student")
public class StudentServlet extends HttpServlet
{
    private final StudentService studentService = new StudentService();

    private final ClassService classService = new ClassService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=utf-8");

        String action = Params.toStr(request.getParameter("action"));

        switch (action)
        {
            case "add":
                addInfo(request, response);
                break;
            case "upd":
                updInfo(request, response);
                break;
            case "del":
                delInfo(request, response);
                break;
            case "addView":
                openAddView(request, response);
                break;
            case "updView":
                openUpdView(request, response);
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
     * 添加学生信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        String name = Params.toStr(request.getParameter("name"));

        String sex = Params.toStr(request.getParameter("sex"));

        Integer classId = Params.toInteger(request.getParameter("gid"));

        if (name.isEmpty() || sex.isEmpty() || classId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "学生信息不完整");

            return;
        }

        Student student = new Student();

        student.setName(name);
        student.setSex(sex);
        student.setClassId(classId);

        studentService.add(student);

        Web.redirect(request, response, "/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改学生信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        String name = Params.toStr(request.getParameter("name"));

        String sex = Params.toStr(request.getParameter("sex"));

        Integer classId = Params.toInteger(request.getParameter("gid"));

        if (id == null || name.isEmpty() || sex.isEmpty() || classId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "学生信息不完整");

            return;
        }

        Student student = studentService.getOne(id);

        if (student == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "学生不存在");

            return;
        }

        student.setName(name);
        student.setSex(sex);
        student.setClassId(classId);

        studentService.update(student);

        Web.redirect(request, response, "/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除学生信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Student student = studentService.getOne(id);

        if (student == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "学生不存在");

            return;
        }

        studentService.delete(student);

        Web.redirect(request, response, "/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 分页查询学生信息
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
            page = studentService.getPageStudent(pageIndex, pageSize);
        }
        else
        {
            page = studentService.getPageStudent(pageIndex, pageSize, name);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/student/list.jsp").forward(request, response);
    }

    /**
     * 打开添加学生信息页面
     */
    public void openAddView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        List<Classroom> classes = classService.getClasses();

        request.setAttribute("classes", classes);

        request.getRequestDispatcher("/pages/student/add.jsp").forward(request, response);
    }

    /**
     * 打开修改学生信息页面
     */
    public void openUpdView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Student student = studentService.getOne(id);

        if (student == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "学生不存在");

            return;
        }

        request.setAttribute("classes", classService.getClasses());

        request.setAttribute("student", student);

        request.getRequestDispatcher("/pages/student/upd.jsp").forward(request, response);
    }
}
