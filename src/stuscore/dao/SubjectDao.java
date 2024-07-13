package stuscore.dao;

import stuscore.comm.Page;
import stuscore.model.Subject;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 考试科目数据处理
 */
public class SubjectDao extends BaseDao
{
    public void add(Subject subject)
    {
        String sql = "INSERT INTO subject (name) VALUES (?)";

        add(sql, subject.getName());
    }

    public void update(Subject subject)
    {
        String sql = "UPDATE subject SET name = ? WHERE id = ?";

        update(sql, subject.getName(), subject.getId());
    }

    public void delete(Subject subject)
    {
        String sql = "DELETE FROM subject WHERE id = ?";

        delete(sql, subject.getId());
    }

    public Subject qryOne(int id)
    {
        String sql = "SELECT id, name FROM subject WHERE id = ?";

        ResultSet rs = query(sql, id);

        Subject subject = null;

        try
        {
            if (rs.next())
            {
                subject = new Subject();
                subject.setId(rs.getInt("id"));
                subject.setName(rs.getString("name"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return subject;
    }

    public Subject qrySubjectByName(String name)
    {
        String sql = "SELECT id, name FROM subject WHERE name = ?";

        ResultSet rs = query(sql, name);

        Subject subject = null;

        try
        {
            while (rs.next())
            {
                subject = new Subject();
                subject.setId(rs.getInt("id"));
                subject.setName(rs.getString("name"));
                subject.setComm(rs.getString("comm"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return subject;
    }

    public Page qryEProjects(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String qrySql = "SELECT id, name FROM subject LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(qrySql, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("comm", rs.getString("comm"));

                res.add(map);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        String countSql = "SELECT count(*) FROM subject";

        int count = qryCount(countSql);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public Page qryEProjects(int pageIndex, int pageSize, String name)
    {
        Page page = new Page();

        String qrySql = "SELECT id, name FROM subject WHERE name LIKE CONCAT('%', ?, '%') LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(qrySql, name, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("comm", rs.getString("comm"));

                res.add(map);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        String countSql = "SELECT count(*) FROM subject WHERE name LIKE CONCAT('%', ?, '%')";

        int count = qryCount(countSql, name);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public List<Subject> qryEProjects()
    {
        String sql = "SELECT id, name FROM subject";

        ResultSet rs = query(sql);

        List<Subject> subjects = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Subject subject = new Subject();

                subject.setId(rs.getInt("id"));
                subject.setName(rs.getString("name"));
                subject.setComm(rs.getString("comm"));

                subjects.add(subject);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return subjects;
    }
}
