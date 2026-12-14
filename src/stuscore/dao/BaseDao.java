package stuscore.dao;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;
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
     * <p>
     * 查询结果先物化到 CachedRowSet，连接与语句随即关闭，避免泄漏连接导致后续写操作锁库
     */
    public ResultSet query(String sql, Object... params)
    {
        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject(i + 1, params[i]);
            }

            try (ResultSet rs = stmt.executeQuery())
            {
                CachedRowSet cached = RowSetProvider.newFactory().createCachedRowSet();

                cached.populate(rs);

                return cached;
            }
        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();

            return null;
        }
    }

    /**
     * 插入数据（INSERT）
     */
    public void add(String sql, Object... params)
    {
        update(sql, params);
    }

    /**
     * 删除数据（DELETE）
     */
    public void delete(String sql, Object... params)
    {
        update(sql, params);
    }

    /**
     * 统计行数（SELECT count(*)）
     */
    public int qryCount(String sql, Object... params)
    {
        int count = 0;

        ResultSet rs = query(sql, params);

        try
        {
            if (rs != null && rs.next())
            {
                count = rs.getInt(1);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        finally
        {
            closeQuietly(rs);
        }

        return count;
    }

    /**
     * 静默关闭结果集
     */
    private void closeQuietly(ResultSet rs)
    {
        try
        {
            if (rs != null)
            {
                rs.close();
            }
        }
        catch (SQLException ignored)
        {
        }
    }

    /**
     * 更新数据（INSERT, UPDATE, DELETE）
     */
    public int update(String sql, Object... params)
    {
        try (Connection conn = connect();
             PreparedStatement stmt = conn.prepareStatement(sql))
        {
            for (int i = 0; i < params.length; i++)
            {
                stmt.setObject(i + 1, params[i]);
            }

            return stmt.executeUpdate();
        }
        catch (ClassNotFoundException | SQLException e)
        {
            e.printStackTrace();

            return 0;
        }
    }
}
