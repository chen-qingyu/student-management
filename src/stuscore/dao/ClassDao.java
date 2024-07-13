package stuscore.dao;

import stuscore.comm.Page;
import stuscore.model.Classroom;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 班级信息数据处理
 */
public class ClassDao extends BaseDao
{
    public void add(Classroom classroom)
    {
        String sql = "INSERT INTO class (college, grade, class) VALUES (?, ?, ?)";

        update(sql, classroom.getCollege(), classroom.getGrade(), classroom.getClassroom());
    }

    public void update(Classroom classroom)
    {
        String sql = "UPDATE class SET college = ?, grade = ?, class = ? WHERE id = ?";

        update(sql, classroom.getCollege(), classroom.getGrade(), classroom.getClassroom(), classroom.getId());
    }

    public void delete(Classroom classroom)
    {
        String sql = "DELETE FROM class WHERE id = ?";

        update(sql, classroom.getId());
    }

    public Classroom selectById(int id)
    {
        String sql = "SELECT * FROM class WHERE id = ?";

        Classroom classroom = null;

        ResultSet rs = query(sql, id);

        try
        {

            if (rs.next())
            {
                classroom = new Classroom();
                classroom.setId(rs.getInt("id"));
                classroom.setCollege(rs.getString("college"));
                classroom.setGrade(rs.getString("grade"));
                classroom.setClassroom(rs.getString("class"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return classroom;
    }

    public Classroom selectByName(String name)
    {
        String sql = "SELECT * FROM class WHERE name = ?";

        Classroom classroom = null;

        ResultSet rs = query(sql, name);
        
        try
        {
            if (rs.next())
            {
                classroom = new Classroom();
                classroom.setId(rs.getInt("id"));
                classroom.setCollege(rs.getString("college"));
                classroom.setGrade(rs.getString("grade"));
                classroom.setClassroom(rs.getString("class"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return classroom;
    }

    public Page selectPage(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String sql = "SELECT * FROM class LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(sql, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("college", rs.getString("college"));
                map.put("grade", rs.getString("grade"));
                map.put("class", rs.getString("class"));

                res.add(map);
            }

            String countSql = "SELECT count(*) FROM class";

            int count = query(countSql).getFetchSize();
            int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

            page.setCount(count);
            page.setPageIndex(pageIndex);
            page.setPageSize(pageSize);
            page.setPageTotal(pageTotal);
            page.setData(res);
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return page;
    }

    public Page selectPage(int pageIndex, int pageSize, String name)
    {
        Page page = new Page();

        String sql = "SELECT id, name, comm FROM class WHERE name LIKE CONCAT('%', '" + name + "', '%') LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(sql, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("college", rs.getString("college"));
                map.put("grade", rs.getString("grade"));
                map.put("class", rs.getString("class"));

                res.add(map);
            }

            String countSql = "SELECT count(*) FROM class WHERE name LIKE CONCAT('%', ?, '%')";

            int count = query(countSql).getFetchSize();
            int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

            page.setCount(count);
            page.setPageIndex(pageIndex);
            page.setPageSize(pageSize);
            page.setPageTotal(pageTotal);
            page.setData(res);
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return page;
    }

    public List<Classroom> selectPage()
    {
        String sql = "SELECT id, name, comm FROM class";
        ResultSet rs = query(sql);
        List<Classroom> classrooms = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Classroom classroom = new Classroom();

                classroom.setId(rs.getInt("id"));
                classroom.setCollege(rs.getString("college"));
                classroom.setGrade(rs.getString("grade"));
                classroom.setClassroom(rs.getString("class"));

                classrooms.add(classroom);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return classrooms;
    }
}
