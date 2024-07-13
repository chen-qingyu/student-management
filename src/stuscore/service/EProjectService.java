package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.SubjectDao;
import stuscore.model.Subject;

import java.util.List;

/**
 * 考试科目业务层
 */
public class EProjectService
{
    private final SubjectDao subjectDao = new SubjectDao();

    public void add(Subject subject)
    {
        subjectDao.add(subject);
    }

    public void update(Subject subject)
    {
        subjectDao.update(subject);
    }

    public void delete(Subject subject)
    {
        subjectDao.delete(subject);
    }

    public Subject getOne(int id)
    {
        return subjectDao.qryOne(id);
    }

    public boolean isExitProjectByName(String name)
    {
        return getEProjectByName(name) != null;
    }

    public Subject getEProjectByName(String name)
    {
        return subjectDao.qrySubjectByName(name);
    }

    public Page getPageEProjects(int pageIndex, int pageSize)
    {
        return subjectDao.qryEProjects(pageIndex, pageSize);
    }

    public Page getPageEProjects(int pageIndex, int pageSize, String name)
    {
        return subjectDao.qryEProjects(pageIndex, pageSize, name);
    }

    public List<Subject> getEProjects()
    {
        return subjectDao.qryEProjects();
    }
}
