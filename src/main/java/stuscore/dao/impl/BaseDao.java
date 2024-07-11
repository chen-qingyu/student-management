package stuscore.dao.impl;

import java.sql.*;
import java.util.Objects;

/**
 * 数据处理工具类，数据处理的公用类
 */
public abstract class BaseDao
{
    /**
     * 获取数据库连接
     *
     * @return 数据库连接对象
     */
    public Connection getConn() throws ClassNotFoundException, SQLException
    {
        // 数据库驱动类
        String DRIVER = "org.sqlite.JDBC";
        Class.forName(DRIVER);

        // 数据库连接地址
        String URL = "jdbc:sqlite:" + Objects.requireNonNull(getClass().getResource("/data.db")).getPath();

        return DriverManager.getConnection(URL);
    }

    /**
     * 创建数据处理执行器
     *
     * @param conn 数据库连接
     * @param sql  执行SQL
     * @return 数据处理执行器
     */
    public PreparedStatement createPstmt(Connection conn, String sql) throws SQLException
    {
        return conn.prepareStatement(sql);
    }

    /**
     * 获取查询结果集合
     *
     * @param sql    执行SQL
     * @param params 附加参数
     */
    public ResultSet getResl(String sql, Object... params)
    {
        ResultSet resl = null;

        try
        {
            Connection conn = getConn();

            PreparedStatement pstmt = createPstmt(conn, sql);

            for (int i = 0; i < params.length; i++)
            {
                pstmt.setObject((i + 1), params[i]);
            }

            resl = pstmt.executeQuery();

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

        return resl;
    }

    public void close(Connection conn, PreparedStatement stmt) throws SQLException
    {
        if (stmt != null)
        {
            stmt.close();
        }

        if (conn != null)
        {
            conn.close();
        }
    }

    /**
     * 数据更新
     *
     * @param sql    执行SQL
     * @param params SQL 执行参数
     */
    public void execUpdate(String sql, Object... params)
    {
        Connection conn;
        try
        {
            conn = getConn();

            PreparedStatement pstmt = createPstmt(conn, sql);

            for (int i = 0; i < params.length; i++)
            {
                pstmt.setObject((i + 1), params[i]);
            }

            pstmt.executeUpdate();

            close(conn, pstmt);

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

    }

    /**
     * 添加数据
     *
     * @param sql    执行SQL
     * @param params SQL占位符对应参数
     */
    public void add(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 修改数据
     *
     * @param sql    执行SQL
     * @param params SQL占位符对应参数
     */
    public void update(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 删除数据
     *
     * @param sql    执行SQL
     * @param params SQL占位符对应参数
     */
    public void delete(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 获取数据总量
     *
     * @param sql    执行SQL
     * @param params 附加参数
     */
    public int qryCount(String sql, Object... params)
    {
        int count = 0;

        ResultSet rs = getResl(sql, params);

        try
        {
            while (rs.next())
            {
                count = rs.getInt("count(*)");
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        catch (NullPointerException ignored)
        {
        }

        return count;
    }
}
