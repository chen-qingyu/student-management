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
        String sql = "INSERT INTO exam (subject_id, date, class_id) VALUES (?, ?, ?)";

        add(sql, exam.getSubjectId(), exam.getDate(), exam.getClassId());
    }

    public void update(Exam exam)
    {
        String sql = "UPDATE exam SET subject_id = ?, date = ?, class_id = ? WHERE id = ?";

        update(sql, exam.getSubjectId(), exam.getDate(), exam.getClassId(), exam.getId());
    }

    public void delete(Exam exam)
    {
        // 先删除考试对应的成绩记录，不然外键约束会阻止删除
        String pre = "DELETE FROM score WHERE exam_id = ?";

        delete(pre, exam.getId());

        String sql = "DELETE FROM exam WHERE id = ?";

        delete(sql, exam.getId());
    }

    public Exam selectById(int id)
    {
        String sql = "SELECT id, subject_id, date, class_id FROM exam WHERE id = ?";

        Exam exam = null;

        ResultSet rs = query(sql, id);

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

        String qrySql = "SELECT id, subject_id, date, class_id FROM exam LIMIT ?, ?";

        List<Map<String, Object>> res = readExams(query(qrySql, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM exam");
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

        String qrySql = "SELECT e.id, e.subject_id, e.date, e.class_id FROM exam e "
                + "JOIN subject s ON e.subject_id = s.id WHERE s.name LIKE ? LIMIT ?, ?";

        List<Map<String, Object>> res = readExams(query(qrySql, like, (pageIndex - 1) * pageSize, pageSize));

        int count = qryCount("SELECT count(*) FROM exam e JOIN subject s ON e.subject_id = s.id WHERE s.name LIKE ?", like);
        int pageTotal = count % pageSize == 0 ? (count / pageSize) : (count / pageSize + 1);

        page.setCount(count);
        page.setPageIndex(pageIndex);
        page.setPageSize(pageSize);
        page.setPageTotal(pageTotal);
        page.setData(res);

        return page;
    }

    private List<Map<String, Object>> readExams(ResultSet rs)
    {
        List<Map<String, Object>> res = new ArrayList<>();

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
        }
        catch (SQLException e)
        {
            e.printStackTrace();
        }

        return res;
    }
}
