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
 * 个人信息请求控制器
 */
@WebServlet("/info")
public class InfoServlet extends HttpServlet
{
    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        request.setCharacterEncoding("UTF-8");

        User user = (User) request.getSession().getAttribute("user");

        if (user == null)
        {
            Web.redirect(request, response, "/login.jsp");

            return;
        }

        String action = Params.toStr(request.getParameter("action"));

        if ("updInfo".equals(action))
        {
            updInfo(request, response, user);
        }
        else if ("updPwd".equals(action))
        {
            updPwd(request, response, user);
        }
        else
        {
            Web.redirect(request, response, "/");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException
    {
        doGet(request, response);
    }

    /**
     * 更改个人信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response, User user) throws IOException, ServletException
    {
        String userName = Params.toStr(request.getParameter("userName"));

        if (userName.isEmpty())
        {
            request.setAttribute("error", "用户名不能为空");

            request.getRequestDispatcher("/pages/info/info.jsp").forward(request, response);

            return;
        }

        user.setUsername(userName);

        userService.update(user);

        request.getSession().setAttribute("user", user);

        Web.redirect(request, response, "/");
    }

    /**
     * 修改密码
     */
    public void updPwd(HttpServletRequest request, HttpServletResponse response, User user) throws ServletException, IOException
    {
        String oldPwd = Params.toStr(request.getParameter("oldPwd"));

        String newPwd = Params.toStr(request.getParameter("newPwd"));

        if (newPwd.isEmpty())
        {
            request.setAttribute("error", "新密码不能为空");

            request.getRequestDispatcher("/pages/info/pwd.jsp").forward(request, response);

            return;
        }

        if (!Password.verify(oldPwd, user.getPassword()))
        {
            request.setAttribute("error", "原始密码输入有误");

            request.getRequestDispatcher("/pages/info/pwd.jsp").forward(request, response);

            return;
        }

        user.setPassword(newPwd);

        userService.update(user);

        request.getSession().setAttribute("user", user);

        Web.redirect(request, response, "/");
    }
}
