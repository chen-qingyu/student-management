package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ClassDao;
import stuscore.dao.ExamDao;
import stuscore.dao.SubjectDao;
import stuscore.model.Classroom;
import stuscore.model.Exam;
import stuscore.model.Subject;

import java.util.Map;

/**
 * 考试信息业务层
 */
public class ExamService
{
    private final ExamDao examDao = new ExamDao();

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

        fillNames(page);

        return page;
    }

    public Page getPageExams(int pageIndex, int pageSize, String name)
    {
        Page page = examDao.selectPage(pageIndex, pageSize, name);

        fillNames(page);

        return page;
    }

    private void fillNames(Page page)
    {
        for (Map<String, Object> map : page.getData())
        {
            int subjectId = (int) map.get("subject_id");
            int classId = (int) map.get("class_id");

            Subject subject = subjectDao.qryOne(subjectId);
            Classroom classroom = classDao.selectById(classId);

            map.put("subject_name", subject == null ? "" : subject.getName());
            map.put("class_name", classroom == null ? "" : classroom.getDisplayName());
        }
    }
}
