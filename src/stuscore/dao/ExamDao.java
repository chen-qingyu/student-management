package stuscore.dao;

import stuscore.comm.Page;
import stuscore.model.Exam;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 考试信息数据处理
 */
public class ExamDao extends BaseDao
{
    public void add(Exam exam)
    {
        String sql = "INSERT INTO exam (subject, date, cid) VALUES (?, ?, ?)";

        update(sql, exam.getSubjectId(), exam.getDate(), exam.getClassId());
    }

    public void update(Exam exam)
    {
        String sql = "UPDATE exam SET subject = ?, date = ?, cid = ? WHERE id = ?";

        update(sql, exam.getSubjectId(), exam.getDate(), exam.getClassId(), exam.getId());
    }

    public void delete(Exam exam)
    {
        // 先删除考试 eid 对应的成绩记录，不然无法删除考试表
        String pre = "DELETE FROM score WHERE eid = ?";

        update(pre, exam.getId());

        String sql = "DELETE FROM exam WHERE id = ?";

        update(sql, exam.getId());
    }

    public Exam selectById(int id)
    {
        String sql = "SELECT * FROM exam WHERE id = ?";

        ResultSet rs = query(sql, id);

        Exam exam = null;

        try
        {
            if (rs.next())
            {
                exam = new Exam();
                exam.setId(rs.getInt("id"));
                exam.setSubjectId(rs.getInt("subject_id"));
                exam.setDate(rs.getString("date"));
                exam.setClassId(rs.getInt("class_id"));
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return exam;
    }

    public Page selectPage(int pageIndex, int pageSize)
    {
        Page page = new Page();

        String qrySql = "SELECT * FROM exam LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(qrySql, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("subject_id", rs.getInt("subject_id"));
                map.put("date", rs.getString("date"));
                map.put("class_id", rs.getInt("class_id"));

                res.add(map);
            }

            String countSql = "SELECT count(*) FROM exam";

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

        String qrySql = "SELECT * FROM exam WHERE name LIKE CONCAT('%', '" + name + "', '%') LIMIT ?, ?";

        List<Map<String, Object>> res = new ArrayList<>();

        ResultSet rs = query(qrySql, (pageIndex - 1) * pageSize, pageSize);

        try
        {
            while (rs.next())
            {
                Map<String, Object> map = new HashMap<>();

                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("etime", rs.getString("etime"));
                map.put("intro", rs.getString("intro"));
                map.put("epid", rs.getInt("epid"));
                map.put("etid", rs.getInt("etid"));
                map.put("gid", rs.getInt("gid"));

                res.add(map);
            }
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        String countSql = "SELECT count(*) FROM exam WHERE name LIKE CONCAT('%', ?, '%')";

        int count = qryCount(countSql, name);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }
}
