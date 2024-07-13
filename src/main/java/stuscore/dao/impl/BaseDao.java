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
     * 获取查询结果集合
     */
    public ResultSet getRes(String sql, Object... params)
    {
        ResultSet res = null;

        try
        {
            Connection conn = getConn();

            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject((i + 1), params[i]);
            }

            res = stmt.executeQuery();

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

        return res;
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
     */
    public void execUpdate(String sql, Object... params)
    {
        try
        {
            Connection conn = getConn();

            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject((i + 1), params[i]);
            }

            stmt.executeUpdate();

            close(conn, stmt);

        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();
        }

    }

    /**
     * 添加数据
     */
    public void add(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 修改数据
     */
    public void update(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 删除数据
     */
    public void delete(String sql, Object... params)
    {
        execUpdate(sql, params);
    }

    /**
     * 获取数据总量
     */
    public int qryCount(String sql, Object... params)
    {
        int count = 0;

        ResultSet rs = getRes(sql, params);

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
