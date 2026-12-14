package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ExamDao;
import stuscore.dao.SubjectDao;
import stuscore.model.Subject;

import java.util.List;

/**
 * 考试科目业务层
 */
public class SubjectService
{
    private final SubjectDao subjectDao = new SubjectDao();

    private final ExamDao examDao = new ExamDao();

    public void add(Subject subject)
    {
        subjectDao.add(subject);
    }

    public void update(Subject subject)
    {
        subjectDao.update(subject);
    }

    /**
     * 删除科目，仍有考试引用时返回 false
     */
    public boolean delete(Subject subject)
    {
        if (examDao.qryCount("SELECT count(*) FROM exam WHERE subject_id = ?", subject.getId()) > 0)
        {
            return false;
        }

        subjectDao.delete(subject);

        return true;
    }

    public Subject getOne(int id)
    {
        return subjectDao.qryOne(id);
    }

    public boolean isExist(String name)
    {
        return subjectDao.qrySubjectByName(name) != null;
    }

    public Page getPageSubjects(int pageIndex, int pageSize)
    {
        return subjectDao.qrySubjects(pageIndex, pageSize);
    }

    public Page getPageSubjects(int pageIndex, int pageSize, String name)
    {
        return subjectDao.qrySubjects(pageIndex, pageSize, name);
    }

    public List<Subject> getSubjects()
    {
        return subjectDao.qrySubjects();
    }
}
