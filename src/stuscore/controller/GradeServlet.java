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
 * 班级信息请求控制器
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
     * 添加班级信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        String college = request.getParameter("college");
        String grade = request.getParameter("grade");
        String classroomName = request.getParameter("classroom");

        if (gradeService.isExitGrade(college, grade, classroomName))
        {
            request.setAttribute("error", "要添加的班级已存在");

            request.getRequestDispatcher("/pages/grade/add.jsp").forward(request, response);
        }
        else
        {
            Classroom classroom = new Classroom();

            classroom.setCollege(college);
            classroom.setGrade(grade);
            classroom.setClassroom(classroomName);

            gradeService.add(classroom);

            response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 修改班级信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));
        String college = request.getParameter("college");
        String grade = request.getParameter("grade");
        String classroomName = request.getParameter("classroom");

        Classroom classroom = gradeService.getOne(id);

        boolean changed = !college.equals(classroom.getCollege())
                || !grade.equals(classroom.getGrade())
                || !classroomName.equals(classroom.getClassroom());

        if (changed && gradeService.isExitGrade(college, grade, classroomName))
        {
            request.setAttribute("error", "要修改的班级已存在");

            request.getRequestDispatcher("/pages/grade/upd.jsp").forward(request, response);
        }
        else
        {
            classroom.setCollege(college);
            classroom.setGrade(grade);
            classroom.setClassroom(classroomName);

            gradeService.update(classroom);

            response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
        }
    }

    /**
     * 删除班级信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Classroom classroom = gradeService.getOne(id);

        gradeService.delete(classroom);

        response.sendRedirect("/stuscore/grade?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 获取指定班级信息
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Classroom classroom = gradeService.getOne(id);

        request.setAttribute("grade", classroom);

        request.getRequestDispatcher("/pages/grade/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询班级信息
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
}
