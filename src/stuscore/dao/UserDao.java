package stuscore.dao;

import stuscore.comm.Page;
import stuscore.model.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户数据处理
 */
public class UserDao extends BaseDao
{
    public void add(User user)
    {
        String sql = "INSERT INTO user (username, password, type) VALUES (?, ?, ?)";

        add(sql, user.getUsername(), user.getPassword(), user.getType());
    }

    public void update(User user)
    {
        String sql = "UPDATE user SET username = ?, password = ?, type = ? WHERE id = ?";

        update(sql, user.getUsername(), user.getPassword(), user.getType(), user.getId());
    }

    public void delete(User user)
    {
        String sql = "DELETE FROM user WHERE id = ?";

        delete(sql, user.getId());
    }

    public User qryOne(int id)
    {
        String sql = "SELECT id, username, password, type FROM user WHERE id = ?";

        return readUser(query(sql, id));
    }

    public User qryUserByName(String userName)
    {
        String sql = "SELECT id, username, password, type FROM user WHERE username = ?";

        return readUser(query(sql, userName));
    }

    public Page qryPageUsers(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String sql = "SELECT id, username, password, type FROM user LIMIT ?, ?";

        List<Map<String, Object>> res = readUsers(query(sql, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM user");
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public Page qryPageUsers(int pageIndex, int pageSize, String userName)
    {
        Page page = new Page();

        String like = "%" + userName + "%";

        String sql = "SELECT id, username, password, type FROM user WHERE username LIKE ? LIMIT ?, ?";

        List<Map<String, Object>> res = readUsers(query(sql, like, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM user WHERE username LIKE ?", like);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    private User readUser(ResultSet rs)
    {
        User user = null;

        try
        {
            if (rs.next())
            {
                user = new User();

                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
                user.setType(rs.getInt("type"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return user;
    }

    private List<Map<String, Object>> readUsers(ResultSet rs)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("username", rs.getString("username"));
                map.put("password", rs.getString("password"));
                map.put("type", rs.getInt("type"));

                res.add(map);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return res;
    }
}
