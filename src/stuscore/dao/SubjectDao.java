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

        Subject subject = null;

        ResultSet rs = query(sql, id);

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

        Subject subject = null;

        ResultSet rs = query(sql, name);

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

    public Page qryEProjects(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String qrySql = "SELECT id, name FROM subject LIMIT ?, ?";

        List<Map<String, Object>> res = readSubjects(query(qrySql, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM subject");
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

        String like = "%" + name + "%";

        String qrySql = "SELECT id, name FROM subject WHERE name LIKE ? LIMIT ?, ?";

        List<Map<String, Object>> res = readSubjects(query(qrySql, like, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM subject WHERE name LIKE ?", like);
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

        List<Subject> subjects = new ArrayList<>();

        ResultSet rs = query(sql);

        try
        {
            while (rs.next())
            {
                Subject subject = new Subject();

                subject.setId(rs.getInt("id"));
                subject.setName(rs.getString("name"));

                subjects.add(subject);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return subjects;
    }

    private List<Map<String, Object>> readSubjects(ResultSet rs)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));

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
