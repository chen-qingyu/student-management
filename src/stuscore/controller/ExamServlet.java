package stuscore.controller;

import stuscore.comm.Page;
import stuscore.model.Classroom;
import stuscore.model.EType;
import stuscore.model.Exam;
import stuscore.model.Subject;
import stuscore.service.EProjectService;
import stuscore.service.ExamService;
import stuscore.service.GradeService;
import stuscore.service.StudentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 考试信息请求控制器
 */
@WebServlet("/exam")
public class ExamServlet extends HttpServlet
{
    private final ExamService examService = new ExamService();

    private final ETypeService eTypeService = new ETypeService();

    private final EProjectService eProjectService = new EProjectService();

    private final GradeService gradeService = new GradeService();

    private final StudentService studentService = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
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
            case "scoreView":
                openScoreView(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }

    /**
     * 添加考试信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        String name = request.getParameter("name");
        String intro = request.getParameter("intro");
        String eTime = request.getParameter("eTime");
        int epId = Integer.parseInt(request.getParameter("epId"));
        int etId = Integer.parseInt(request.getParameter("etId"));
        int gId = Integer.parseInt(request.getParameter("gId"));

        Exam exam = new Exam();
        exam.setName(name);
        exam.setIntro(intro);
        exam.setDate(eTime);
        exam.setSubjectId(epId);
        exam.setEtId(etId);
        exam.setClassId(gId);

        examService.add(exam);

        response.sendRedirect("/stuscore/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改考试信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        String name = request.getParameter("name");
        String intro = request.getParameter("intro");
        String eTime = request.getParameter("eTime");
        int epId = Integer.parseInt(request.getParameter("epId"));
        int etId = Integer.parseInt(request.getParameter("etId"));
        int gId = Integer.parseInt(request.getParameter("gId"));
        int id = Integer.parseInt(request.getParameter("id"));

        Exam exam = examService.getOne(id);
        exam.setName(name);
        exam.setIntro(intro);
        exam.setDate(eTime);
        exam.setSubjectId(epId);
        exam.setEtId(etId);
        exam.setClassId(gId);

        examService.update(exam);

        response.sendRedirect("/stuscore/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除考试信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Exam exam = examService.getOne(id);

        examService.delete(exam);

        response.sendRedirect("/stuscore/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 分页查询考试信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int pageIndex = Integer.parseInt(request.getParameter("pageIndex"));
        int pageSize = Integer.parseInt(request.getParameter("pageSize"));
        String name = request.getParameter("name");

        Page page;
        if (name != null && !name.equals(""))
        {
            page = examService.getPageExams(pageIndex, pageSize, name);
        }
        else
        {
            page = examService.getPageExams(pageIndex, pageSize);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/exam/list.jsp").forward(request, response);
    }

    /**
     * 打开添加考试信息页面
     */
    public void openAddView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        List<Subject> projects = eProjectService.getEProjects();
        List<EType> types = eTypeService.getETypes();
        List<Classroom> classrooms = gradeService.getGrades();

        request.setAttribute("projects", projects);
        request.setAttribute("types", types);
        request.setAttribute("grades", classrooms);

        request.getRequestDispatcher("/pages/exam/add.jsp").forward(request, response);
    }

    /**
     * 打开修改考试信息页面
     */
    public void openUpdView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int id = Integer.parseInt(request.getParameter("id"));

        Exam exam = examService.getOne(id);
        List<Subject> projects = eProjectService.getEProjects();
        List<EType> types = eTypeService.getETypes();
        List<Classroom> classrooms = gradeService.getGrades();

        request.setAttribute("projects", projects);
        request.setAttribute("types", types);
        request.setAttribute("grades", classrooms);
        request.setAttribute("exam", exam);

        request.getRequestDispatcher("/pages/exam/upd.jsp").forward(request, response);
    }

    /**
     * 打开成绩编辑页面
     */
    public void openScoreView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        int gId = Integer.parseInt(request.getParameter("gId"));
        int eId = Integer.parseInt(request.getParameter("eId"));
        String name = request.getParameter("name");

        Exam exam = examService.getOne(eId);
        List<Map<String, Object>> students;
        if (name != null && !name.equals(""))
        {
            students = studentService.getStudentsWithGradeAndScore(gId, eId, name);
        }
        else
        {
            students = studentService.getStudentsWithGradeAndScore(gId, eId);
        }
        request.setAttribute("exam", exam);
        request.setAttribute("students", students);

        request.getRequestDispatcher("/pages/exam/score.jsp").forward(request, response);
    }
}
