package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ClassDao;
import stuscore.dao.ScoreDao;
import stuscore.dao.StudentDao;
import stuscore.model.Classroom;
import stuscore.model.Score;
import stuscore.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生信息业务
 */
public class StudentService
{
    private final StudentDao studentDao = new StudentDao();

    private final ClassDao classDao = new ClassDao();

    private final ScoreDao scoreDao = new ScoreDao();

    public void add(Student student)
    {
        studentDao.add(student);
    }

    public void update(Student student)
    {
        studentDao.update(student);
    }

    public void delete(Student student)
    {
        studentDao.delete(student);
    }

    public Student getOne(int id)
    {
        return studentDao.qryOne(id);
    }

    public Page getPageStudent(int pageIndex, int pageSize)
    {
        Page page = studentDao.qryStudents(pageIndex, pageSize);

        for (Map<String, Object> map : page.getData())
        {
            int gId = (int) map.get("gid");

            Classroom classroom = classDao.selectById(gId);

            map.put("gname", classroom.getName());
        }

        return page;
    }

    public Page getPageStudent(int pageIndex, int pageSize, String name)
    {
        Page page = studentDao.qryStudents(pageIndex, pageSize, name);

        for (Map<String, Object> map : page.getData())
        {
            int gId = (int) map.get("gid");

            Classroom classroom = classDao.selectById(gId);

            map.put("gname", classroom.getName());
        }

        return page;
    }

    public List<Map<String, Object>> getStudentsWithGradeAndScore(int gId, int eId)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        List<Student> students = studentDao.qryStudentsByGId(gId);

        for (Student student : students)
        {
            Map<String, Object> temp = new HashMap<>();
            temp.put("id", student.getId());
            temp.put("name", student.getName());
            temp.put("sex", student.getSex());
            temp.put("age", student.getAge());
            temp.put("gid", student.getClassId());

            Score score = scoreDao.qryScore(student.getId(), eId);
            if (score == null)
            {
                temp.put("score", null);
            }
            else
            {
                temp.put("score", score.getScore());
            }

            Classroom classroom = classDao.selectById(gId);
            temp.put("gid", classroom.getId());
            temp.put("gname", classroom.getName());

            res.add(temp);
        }

        return res;
    }

    public List<Map<String, Object>> getStudentsWithGradeAndScore(int gId, int eId, String name)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        List<Student> students = studentDao.qryStudentsByGIdAndName(gId, name);

        for (Student student : students)
        {
            Map<String, Object> temp = new HashMap<>();
            temp.put("id", student.getId());
            temp.put("name", student.getName());
            temp.put("sex", student.getSex());
            temp.put("age", student.getAge());
            temp.put("gid", student.getClassId());

            Score score = scoreDao.qryScore(student.getId(), eId);
            if (score == null)
            {
                temp.put("score", null);
            }
            else
            {
                temp.put("score", score.getScore());
            }

            Classroom classroom = classDao.selectById(gId);
            temp.put("gid", classroom.getId());
            temp.put("gname", classroom.getName());

            res.add(temp);
        }

        return res;
    }
}
