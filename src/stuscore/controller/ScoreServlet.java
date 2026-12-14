package stuscore.controller;

import stuscore.comm.Params;
import stuscore.service.ScoreService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 学生成绩请求控制器
 */
@WebServlet("/score")
public class ScoreServlet extends HttpServlet
{
    private final ScoreService scoreService = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        request.setCharacterEncoding("UTF-8");

        String action = Params.toStr(request.getParameter("action"));

        if (!"edit".equals(action))
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "未知操作");

            return;
        }

        Integer examId = Params.toInteger(request.getParameter("eId"));

        if (examId == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 eId");

            return;
        }

        scoreService.editScore(request.getParameterValues("sIds[]"), request.getParameterValues("scores[]"), examId);

        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        doGet(request, response);
    }
}
