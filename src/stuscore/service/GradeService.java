package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ClassDao;
import stuscore.model.Classroom;

import java.util.List;

/**
 * 年级信息业务层数据处理
 */
public class GradeService
{
    private final ClassDao classDao = new ClassDao();

    public void add(Classroom classroom)
    {
        classDao.add(classroom);
    }

    public void update(Classroom classroom)
    {
        classDao.update(classroom);
    }

    public void delete(Classroom classroom)
    {
        classDao.delete(classroom);
    }

    public Classroom getOne(int id)
    {
        return classDao.selectById(id);
    }

    public boolean isExitGrade(String name)
    {
        return getGradeByName(name) != null;
    }

    public Classroom getGradeByName(String name)
    {
        return classDao.selectByName(name);
    }

    public Page getPageGrades(int pageIndex, int pageSize)
    {
        return classDao.selectPage(pageIndex, pageSize);
    }

    public Page getPageGrades(int pageIndex, int pageSize, String name)
    {
        return classDao.selectPage(pageIndex, pageSize, name);
    }

    public List<Classroom> getGrades()
    {
        return classDao.selectPage();
    }
}
