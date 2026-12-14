package stuscore.filter;

import stuscore.model.User;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录与角色校验：未登录跳登录页，越权访问返回 403
 */
@WebFilter("/*")
public class AuthFilter implements Filter
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException
    {
        HttpServletRequest req = (HttpServletRequest) request;

        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI().substring(req.getContextPath().length());

        if (isPublic(path))
        {
            chain.doFilter(request, response);

            return;
        }

        User user = (User) req.getSession().getAttribute("user");

        if (user == null)
        {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");

            return;
        }

        if (!isAllowed(path, user.getType()))
        {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无权访问该资源");

            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isPublic(String path)
    {
        return path.equals("/")
                || path.equals("/login")
                || path.equals("/login.jsp")
                || path.equals("/favicon.ico")
                || path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/fonts/")
                || path.startsWith("/imgs/");
    }

    private boolean isAllowed(String path, int type)
    {
        if (path.equals("/info")
                || path.equals("/logout")
                || path.equals("/pages/index.jsp")
                || path.startsWith("/pages/info/"))
        {
            return true;
        }

        if (type == 0)
        {
            return path.equals("/user")
                    || path.startsWith("/pages/user/")
                    || path.equals("/subject")
                    || path.startsWith("/pages/subject/");
        }

        return path.equals("/class")
                || path.startsWith("/pages/class/")
                || path.equals("/student")
                || path.startsWith("/pages/student/")
                || path.equals("/exam")
                || path.startsWith("/pages/exam/")
                || path.equals("/score");
    }
}
