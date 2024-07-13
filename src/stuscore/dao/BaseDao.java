package stuscore.dao;

import java.sql.*;
import java.util.Objects;

/**
 * 数据处理工具类，数据处理的公用类
 */
public abstract class BaseDao
{
    /**
     * 获取数据库连接
     */
    public Connection connect() throws ClassNotFoundException, SQLException
    {
        // 数据库驱动类
        Class.forName("org.sqlite.JDBC");

        // 数据库连接地址
        String URL = "jdbc:sqlite:" + Objects.requireNonNull(getClass().getResource("/data.db")).getPath();

        return DriverManager.getConnection(URL);
    }

    /**
     * 关闭数据库连接
     */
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
     * 查询数据（SELECT）
     */
    public ResultSet query(String sql, Object... params)
    {
        ResultSet res = null;

        try
        {
            Connection conn = connect();

            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject(i + 1, params[i]);
            }

            res = stmt.executeQuery();

            close(conn, stmt);

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

        return res;
    }

    /**
     * 更新数据（INSERT, UPDATE, DELETE）
     */
    public int update(String sql, Object... params)
    {
        int rows = 0;

        try
        {
            Connection conn = connect();

            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject(i + 1, params[i]);
            }

            rows = stmt.executeUpdate();

            close(conn, stmt);

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

        return rows;
    }
}
