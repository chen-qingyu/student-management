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

        add(sql, classroom.getCollege(), classroom.getGrade(), classroom.getClassroom());
    }

    public void update(Classroom classroom)
    {
        String sql = "UPDATE class SET college = ?, grade = ?, class = ? WHERE id = ?";

        update(sql, classroom.getCollege(), classroom.getGrade(), classroom.getClassroom(), classroom.getId());
    }

    public void delete(Classroom classroom)
    {
        String sql = "DELETE FROM class WHERE id = ?";

        delete(sql, classroom.getId());
    }

    public Classroom selectById(int id)
    {
        String sql = "SELECT id, college, grade, class FROM class WHERE id = ?";

        return readClassroom(query(sql, id));
    }

    public Classroom selectByFull(String college, String grade, String classroom)
    {
        String sql = "SELECT id, college, grade, class FROM class WHERE college = ? AND grade = ? AND class = ?";

        return readClassroom(query(sql, college, grade, classroom));
    }

    public Page selectPage(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String sql = "SELECT id, college, grade, class FROM class LIMIT ?, ?";

        List<Map<String, Object>> res = readClassrooms(query(sql, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM class");
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public Page selectPage(int pageIndex, int pageSize, String name)
    {
        Page page = new Page();

        String like = "%" + name + "%";

        String sql = "SELECT id, college, grade, class FROM class WHERE class LIKE ? LIMIT ?, ?";

        List<Map<String, Object>> res = readClassrooms(query(sql, like, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM class WHERE class LIKE ?", like);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public List<Classroom> selectPage()
    {
        String sql = "SELECT id, college, grade, class FROM class";

        return readClassroomList(query(sql));
    }

    private Classroom readClassroom(ResultSet rs)
    {
        Classroom classroom = null;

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

    private List<Classroom> readClassroomList(ResultSet rs)
    {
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

    private List<Map<String, Object>> readClassrooms(ResultSet rs)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("college", rs.getString("college"));
                map.put("grade", rs.getString("grade"));
                map.put("classroom", rs.getString("class"));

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
