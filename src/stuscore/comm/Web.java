package stuscore.comm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Web 层工具类
 */
public final class Web
{
    private Web()
    {
    }

    /**
     * 站内重定向，自动带上应用上下文路径
     */
    public static void redirect(HttpServletRequest request, HttpServletResponse response, String path) throws IOException
    {
        response.sendRedirect(request.getContextPath() + path);
    }
}
