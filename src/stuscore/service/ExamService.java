package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ClassDao;
import stuscore.dao.ETypeDao;
import stuscore.dao.ExamDao;
import stuscore.dao.SubjectDao;
import stuscore.model.Classroom;
import stuscore.model.EType;
import stuscore.model.Exam;
import stuscore.model.Subject;

import java.util.Map;

/**
 * 考试信息业务层
 */
public class ExamService
{
    private final ExamDao examDao = new ExamDao();

    private final ETypeDao eTypeDao = new ETypeDao();

    private final SubjectDao subjectDao = new SubjectDao();

    private final ClassDao classDao = new ClassDao();

    public void add(Exam exam)
    {
        examDao.add(exam);
    }

    public void update(Exam exam)
    {
        examDao.update(exam);
    }

    public void delete(Exam exam)
    {
        examDao.delete(exam);
    }

    public Exam getOne(int id)
    {
        return examDao.selectById(id);
    }

    public Page getPageExams(int pageIndex, int pageSize)
    {
        Page page = examDao.selectPage(pageIndex, pageSize);

        for (Map<String, Object> map : page.getData())
        {
            int etId = (int) map.get("etid");
            int epId = (int) map.get("epid");
            int gId = (int) map.get("gid");

            EType eType = eTypeDao.qryOne(etId);
            Subject subject = subjectDao.qryOne(epId);
            Classroom classroom = classDao.selectById(gId);

            if (eType != null && subject != null && classroom != null)
            {
                map.put("tname", eType.getName());
                map.put("pname", subject.getName());
                map.put("gname", classroom.getName());
            }
        }

        return page;
    }

    public Page getPageExams(int pageIndex, int pageSize, String name)
    {
        Page page = examDao.selectPage(pageIndex, pageSize, name);

        for (Map<String, Object> map : page.getData())
        {
            int etId = (int) map.get("etid");
            int epId = (int) map.get("epid");
            int gId = (int) map.get("gid");

            EType eType = eTypeDao.qryOne(etId);
            Subject subject = subjectDao.qryOne(epId);
            Classroom classroom = classDao.selectById(gId);

            map.put("tname", eType.getName());
            map.put("pname", subject.getName());
            map.put("gname", classroom.getName());
        }

        return page;
    }
}
