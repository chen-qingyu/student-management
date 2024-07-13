package stuscore.dao;

import stuscore.comm.Page;
import stuscore.entity.EProject;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 考试科目数据处理
 */
public class EProjectDao extends BaseDao
{
    public void add(EProject eProject)
    {
        String sql = "INSERT INTO eproject (name, comm) VALUES (?, ?)";

        add(sql, eProject.getName(), eProject.getComm());
    }

    public void update(EProject eProject)
    {
        String sql = "UPDATE eproject SET name = ?, comm = ? WHERE id = ?";

        update(sql, eProject.getName(), eProject.getComm(), eProject.getId());
    }

    public void delete(EProject eProject)
    {
        String sql = "DELETE FROM eproject WHERE id = ?";

        delete(sql, eProject.getId());
    }

    public EProject qryOne(int id)
    {
        String sql = "SELECT id, name, comm FROM eproject WHERE id = ?";

        ResultSet rs = getRes(sql, id);

        EProject eProject = null;

        try
        {
            while (rs.next())
            {
                eProject = new EProject();
                eProject.setId(rs.getInt("id"));
                eProject.setName(rs.getString("name"));
                eProject.setComm(rs.getString("comm"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }
        catch (NullPointerException ignored)
        {
        }

        return eProject;
    }

    public EProject qryEProjectByName(String name)
    {
        String sql = "SELECT id, name, comm FROM eproject WHERE name = ?";

        ResultSet rs = getRes(sql, name);

        EProject eProject = null;

        try
        {
            while (rs.next())
            {
                eProject = new EProject();
                eProject.setId(rs.getInt("id"));
                eProject.setName(rs.getString("name"));
                eProject.setComm(rs.getString("comm"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return eProject;
    }

    public Page qryEProjects(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String qrySql = "SELECT id, name, comm FROM eproject LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = getRes(qrySql, (pageIndex - 1) * pageSize, pageSize);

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

        String countSql = "SELECT count(*) FROM eproject";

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

        String qrySql = "SELECT id, name, comm FROM eproject WHERE name LIKE CONCAT('%', ?, '%') LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = getRes(qrySql, name, (pageIndex - 1) * pageSize, pageSize);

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

        String countSql = "SELECT count(*) FROM eproject WHERE name LIKE CONCAT('%', ?, '%')";

        int count = qryCount(countSql, name);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public List<EProject> qryEProjects()
    {
        String sql = "SELECT id, name, comm FROM eproject";

        ResultSet rs = getRes(sql);

        List<EProject> eProjects = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                EProject eProject = new EProject();

                eProject.setId(rs.getInt("id"));
                eProject.setName(rs.getString("name"));
                eProject.setComm(rs.getString("comm"));

                eProjects.add(eProject);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return eProjects;
    }
}
