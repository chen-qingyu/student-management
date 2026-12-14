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

        fillClassName(page);

        return page;
    }

    public Page getPageStudent(int pageIndex, int pageSize, String name)
    {
        Page page = studentDao.qryStudents(pageIndex, pageSize, name);

        fillClassName(page);

        return page;
    }

    public List<Map<String, Object>> getStudentsWithClassAndScore(int classId, int examId)
    {
        return buildStudentScores(studentDao.qryStudentsByClassId(classId), classId, examId);
    }

    public List<Map<String, Object>> getStudentsWithClassAndScore(int classId, int examId, String name)
    {
        return buildStudentScores(studentDao.qryStudentsByClassIdAndName(classId, name), classId, examId);
    }

    private void fillClassName(Page page)
    {
        for (Map<String, Object> map : page.getData())
        {
            int classId = (int) map.get("class_id");

            Classroom classroom = classDao.selectById(classId);

            map.put("class_name", classroom == null ? "" : classroom.getDisplayName());
        }
    }

    private List<Map<String, Object>> buildStudentScores(List<Student> students, int classId, int examId)
    {
        List<Map<String, Object>> res = new ArrayList<>();

        Classroom classroom = classDao.selectById(classId);

        String className = classroom == null ? "" : classroom.getDisplayName();

        for (Student student : students)
        {
            Map<String, Object> temp = new HashMap<>();

            temp.put("id", student.getId());
            temp.put("name", student.getName());
            temp.put("sex", student.getSex());
            temp.put("class_id", student.getClassId());
            temp.put("class_name", className);

            Score score = scoreDao.qryScore(student.getId(), examId);

            temp.put("score", score == null ? null : score.getScore());

            res.add(temp);
        }

        return res;
    }
}
