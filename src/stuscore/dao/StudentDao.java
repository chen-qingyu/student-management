package stuscore.dao;

import stuscore.comm.Page;
import stuscore.model.Student;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生信息数据处理
 */
public class StudentDao extends BaseDao
{
    public void add(Student student)
    {
        String sql = "INSERT INTO student (name, sex, class_id) VALUES (?, ?, ?)";

        add(sql, student.getName(), student.getSex(), student.getClassId());
    }

    public void update(Student student)
    {
        String sql = "UPDATE student SET name = ?, sex = ?, class_id = ? WHERE id = ?";

        update(sql, student.getName(), student.getSex(), student.getClassId(), student.getId());
    }

    public void delete(Student student)
    {
        // 先删除学生对应的成绩记录，否则外键约束会阻止删除
        String pre = "DELETE FROM score WHERE student_id = ?";

        delete(pre, student.getId());

        String sql = "DELETE FROM student WHERE id = ?";

        delete(sql, student.getId());
    }

    public Student qryOne(int id)
    {
        String sql = "SELECT id, name, sex, class_id FROM student WHERE id = ?";

        ResultSet rs = query(sql, id);

        Student student = null;

        try
        {
            if (rs.next())
            {
                student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setSex(rs.getString("sex"));
                student.setClassId(rs.getInt("class_id"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return student;
    }

    public Page qryStudents(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String qrySql = "SELECT id, name, sex, class_id FROM student LIMIT ?, ?";

        List<Map<String, Object>> res = readStudents(query(qrySql, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM student");
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public Page qryStudents(int pageIndex, int pageSize, String name)
    {
        Page page = new Page();

        String like = "%" + name + "%";

        String qrySql = "SELECT id, name, sex, class_id FROM student WHERE name LIKE ? LIMIT ?, ?";

        List<Map<String, Object>> res = readStudents(query(qrySql, like, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM student WHERE name LIKE ?", like);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    public List<Student> qryStudentsByClassId(int classId)
    {
        String sql = "SELECT id, name, sex, class_id FROM student WHERE class_id = ?";

        return readStudentList(query(sql, classId));
    }

    public List<Student> qryStudentsByClassIdAndName(int classId, String name)
    {
        String sql = "SELECT id, name, sex, class_id FROM student WHERE class_id = ? AND name LIKE ?";

        return readStudentList(query(sql, classId, "%" + name + "%"));
    }

    private List<Map<String, Object>> readStudents(ResultSet rs)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("sex", rs.getString("sex"));
                map.put("class_id", rs.getInt("class_id"));

                res.add(map);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return res;
    }

    private List<Student> readStudentList(ResultSet rs)
    {
        List<Student> students = new ArrayList<>();

        try
        {
            while (rs.next())
            {
                Student student = new Student();

                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setSex(rs.getString("sex"));
                student.setClassId(rs.getInt("class_id"));

                students.add(student);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return students;
    }
}
