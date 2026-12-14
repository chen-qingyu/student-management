package stuscore.controller;

import stuscore.comm.Page;
import stuscore.comm.Params;
import stuscore.comm.Web;
import stuscore.model.Classroom;
import stuscore.model.Exam;
import stuscore.model.Subject;
import stuscore.service.ClassService;
import stuscore.service.ExamService;
import stuscore.service.StudentService;
import stuscore.service.SubjectService;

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

    private final SubjectService subjectService = new SubjectService();

    private final ClassService classService = new ClassService();

    private final StudentService studentService = new StudentService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");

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
            case "scoreView":
                openScoreView(request, response);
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
     * 添加考试信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        String date = Params.toStr(request.getParameter("eTime"));

        Integer subjectId = Params.toInteger(request.getParameter("epId"));

        Integer classId = Params.toInteger(request.getParameter("gId"));

        if (date.isEmpty() || subjectId == null || classId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "考试信息不完整");

            return;
        }

        Exam exam = new Exam();

        exam.setDate(date);
        exam.setSubjectId(subjectId);
        exam.setClassId(classId);

        examService.add(exam);

        Web.redirect(request, response, "/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改考试信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        String date = Params.toStr(request.getParameter("eTime"));

        Integer subjectId = Params.toInteger(request.getParameter("epId"));

        Integer classId = Params.toInteger(request.getParameter("gId"));

        if (id == null || date.isEmpty() || subjectId == null || classId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "考试信息不完整");

            return;
        }

        Exam exam = examService.getOne(id);

        if (exam == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "考试不存在");

            return;
        }

        exam.setDate(date);
        exam.setSubjectId(subjectId);
        exam.setClassId(classId);

        examService.update(exam);

        Web.redirect(request, response, "/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除考试信息
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Exam exam = examService.getOne(id);

        if (exam == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "考试不存在");

            return;
        }

        examService.delete(exam);

        Web.redirect(request, response, "/exam?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 分页查询考试信息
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
            page = examService.getPageExams(pageIndex, pageSize);
        }
        else
        {
            page = examService.getPageExams(pageIndex, pageSize, name);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/exam/list.jsp").forward(request, response);
    }

    /**
     * 打开添加考试信息页面
     */
    public void openAddView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        List<Subject> subjects = subjectService.getSubjects();

        List<Classroom> classes = classService.getClasses();

        request.setAttribute("subjects", subjects);
        request.setAttribute("classes", classes);

        request.getRequestDispatcher("/pages/exam/add.jsp").forward(request, response);
    }

    /**
     * 打开修改考试信息页面
     */
    public void openUpdView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        Exam exam = examService.getOne(id);

        if (exam == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "考试不存在");

            return;
        }

        request.setAttribute("subjects", subjectService.getSubjects());
        request.setAttribute("classes", classService.getClasses());
        request.setAttribute("exam", exam);

        request.getRequestDispatcher("/pages/exam/upd.jsp").forward(request, response);
    }

    /**
     * 打开成绩编辑页面
     */
    public void openScoreView(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        Integer classId = Params.toInteger(request.getParameter("gId"));

        Integer examId = Params.toInteger(request.getParameter("eId"));

        if (classId == null || examId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 gId 或 eId");

            return;
        }

        Exam exam = examService.getOne(examId);

        if (exam == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "考试不存在");

            return;
        }

        String name = Params.toStr(request.getParameter("name"));

        List<Map<String, Object>> students;

        if (name.isEmpty())
        {
            students = studentService.getStudentsWithClassAndScore(classId, examId);
        }
        else
        {
            students = studentService.getStudentsWithClassAndScore(classId, examId, name);
        }

        request.setAttribute("exam", exam);
        request.setAttribute("students", students);

        request.getRequestDispatcher("/pages/exam/score.jsp").forward(request, response);
    }
}
