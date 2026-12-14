package stuscore.controller;

import stuscore.comm.Params;
import stuscore.comm.Password;
import stuscore.comm.Web;
import stuscore.model.User;
import stuscore.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 系统登录控制器
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet
{
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");

        String userName = Params.toStr(request.getParameter("userName"));

        String passWord = Params.toStr(request.getParameter("passWord"));

        User user = userService.getUserByName(userName);

        if (user == null || !Password.verify(passWord, user.getPassword()))
        {
            request.setAttribute("error", "账号或密码错误");

            request.getRequestDispatcher("/login.jsp").forward(request, response);

            return;
        }

        request.getSession().setAttribute("user", user);

        Web.redirect(request, response, "/");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }
}
