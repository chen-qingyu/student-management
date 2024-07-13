package stuscore.controller;

import stuscore.comm.Page;
import stuscore.entity.Grade;
import stuscore.entity.Student;
import stuscore.service.GradeService;
import stuscore.service.StudentService;
import stuscore.service.impl.GradeServiceImpl;
import stuscore.service.impl.StudentServiceImpl;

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
    private final StudentService studentService = new StudentServiceImpl();

    private final GradeService gradeService = new GradeServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        switch (action)
        {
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
            case "addView":
                openAddView(request, response);
                break;
            case "updView":
                openUpdView(request, response);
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
        String name = request.getParameter("name");
        int sex = Integer.parseInt(request.getParameter("sex"));
        int age = Integer.parseInt(request.getParameter("age"));
        String comm = request.getParameter("comm");
        int gId = Integer.parseInt(request.getParameter("gid"));

        Student student = new Student();
        student.setName(name);
        student.setSex(sex);
        student.setAge(age);
        student.setComm(comm);
        student.setGid(gId);

        studentService.add(student);

        response.sendRedirect("/stuscore/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改学生信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        int sex = Integer.parseInt(request.getParameter("sex"));
        int age = Integer.parseInt(request.getParameter("age"));
        String comm = request.getParameter("comm");
        int gId = Integer.parseInt(request.getParameter("gid"));

        Student student = studentService.getOne(id);
        student.setName(name);
        student.setSex(sex);
        student.setAge(age);
        student.setComm(comm);
        student.setGid(gId);

        studentService.update(student);

        response.sendRedirect("/stuscore/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除学生信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Student student = studentService.getOne(id);

        studentService.delete(student);

        response.sendRedirect("/stuscore/student?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 分页查询学生信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        String name = request.getParameter("name");

        Page page;
        if (name != null && !name.equals(""))
        {
            page = studentService.getPageStudent(pageIndex, pageSize, name);
        }
        else
        {
            page = studentService.getPageStudent(pageIndex, pageSize);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/student/list.jsp").forward(request, response);
    }

    /**
     * 打开添加学生信息页面
     */
    public void openAddView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        List<Grade> grades = gradeService.getGrades();

        request.setAttribute("grades", grades);

        request.getRequestDispatcher("/pages/student/add.jsp").forward(request, response);
    }

    /**
     * 打开修改学生信息页面
     */
    public void openUpdView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Student student = studentService.getOne(id);

        List<Grade> grades = gradeService.getGrades();

        request.setAttribute("grades", grades);

        request.setAttribute("student", student);

        request.getRequestDispatcher("/pages/student/upd.jsp").forward(request, response);
    }
}
