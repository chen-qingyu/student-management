package stuscore.controller;

import stuscore.comm.Page;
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
 * 用户信息请求控制器
 */
@WebServlet("/user")
public class UserServlet extends HttpServlet
{
    private static final String DEFAULT_PASSWORD = "123456";

    private final UserService userService = new UserService();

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
     * 打开修改用户信息的详情页
     */
    public void descInfo(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        User user = userService.getOne(id);

        if (user == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "用户不存在");

            return;
        }

        request.setAttribute("user", user);

        request.getRequestDispatcher("/pages/user/upd.jsp").forward(request, response);
    }

    /**
     * 分页查询用户信息
     */
    public void pageInfo(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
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

        String userName = Params.toStr(request.getParameter("userName"));

        Page page;

        if (userName.isEmpty())
        {
            page = userService.getPageUser(pageIndex, pageSize);
        }
        else
        {
            page = userService.getPageUser(pageIndex, pageSize, userName);
        }

        request.setAttribute("page", page);

        request.getRequestDispatcher("/pages/user/list.jsp").forward(request, response);
    }

    /**
     * 添加用户信息
     */
    public void addInfo(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
    {
        String userName = Params.toStr(request.getParameter("userName"));

        if (userName.isEmpty())
        {
            request.setAttribute("error", "用户名不能为空");

            request.getRequestDispatcher("/pages/user/add.jsp").forward(request, response);

            return;
        }

        if (isExist(userName))
        {
            request.setAttribute("error", "要添加的用户已存在");

            request.getRequestDispatcher("/pages/user/add.jsp").forward(request, response);

            return;
        }

        User user = new User();

        user.setUsername(userName);
        user.setPassword(DEFAULT_PASSWORD);
        user.setType(1);

        userService.add(user);

        Web.redirect(request, response, "/user?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 修改用户信息
     */
    public void updInfo(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        String userName = Params.toStr(request.getParameter("userName"));

        if (id == null || userName.isEmpty())
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "用户名不能为空");

            return;
        }

        User user = userService.getOne(id);

        if (user == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "用户不存在");

            return;
        }

        if (!userName.equals(user.getUsername()) && isExist(userName))
        {
            request.setAttribute("user", user);

            request.setAttribute("error", "要修改的用户已存在");

            request.getRequestDispatcher("/pages/user/upd.jsp").forward(request, response);

            return;
        }

        user.setUsername(userName);

        userService.update(user);

        Web.redirect(request, response, "/user?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 删除用户信息，系统管理员账号不可删除
     */
    public void delInfo(HttpServletRequest request, HttpServletResponse response) throws IOException
    {
        Integer id = Params.toInteger(request.getParameter("id"));

        if (id == null)
        {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "缺少参数 id");

            return;
        }

        User user = userService.getOne(id);

        if (user == null)
        {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "用户不存在");

            return;
        }

        User current = (User) request.getSession().getAttribute("user");

        if (user.getType() == 0 || (current != null && current.getId() == id))
        {
            Web.redirect(request, response, "/user?action=page&pageIndex=1&pageSize=10&msg=protected");

            return;
        }

        userService.delete(user);

        Web.redirect(request, response, "/user?action=page&pageIndex=1&pageSize=10");
    }

    /**
     * 检查用户信息是否存在
     */
    public boolean isExist(String name)
    {
        return userService.isExitUser(name);
    }
}
