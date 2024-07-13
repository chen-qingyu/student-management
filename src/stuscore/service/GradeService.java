package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.GradeDao;
import stuscore.entity.Grade;

import java.util.List;

/**
 * 年级信息业务层数据处理
 */
public class GradeService
{
    private final GradeDao gradeDao = new GradeDao();

    public void add(Grade grade)
    {
        gradeDao.add(grade);
    }

    public void update(Grade grade)
    {
        gradeDao.update(grade);
    }

    public void delete(Grade grade)
    {
        gradeDao.delete(grade);
    }

    public Grade getOne(int id)
    {
        return gradeDao.qryOne(id);
    }

    public boolean isExitGrade(String name)
    {
        return getGradeByName(name) != null;
    }

    public Grade getGradeByName(String name)
    {
        return gradeDao.qryGradeByName(name);
    }

    public Page getPageGrades(int pageIndex, int pageSize)
    {
        return gradeDao.qryGrades(pageIndex, pageSize);
    }

    public Page getPageGrades(int pageIndex, int pageSize, String name)
    {
        return gradeDao.qryGrades(pageIndex, pageSize, name);
    }

    public List<Grade> getGrades()
    {
        return gradeDao.qryGrades();
    }
}
