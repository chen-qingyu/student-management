package stuscore.service.impl;

import stuscore.comm.Page;
import stuscore.dao.GradeDao;
import stuscore.dao.impl.GradeDaoImpl;
import stuscore.entity.Grade;
import stuscore.service.GradeService;

import java.util.List;

/**
 * 年级信息业务层数据处理接口实现类
 */
public class GradeServiceImpl implements GradeService
{
    private final GradeDao gradeDao = new GradeDaoImpl();

    @Override
    public void add(Grade grade)
    {
        gradeDao.add(grade);
    }

    @Override
    public void update(Grade grade)
    {
        gradeDao.update(grade);
    }

    @Override
    public void delete(Grade grade)
    {
        gradeDao.delete(grade);
    }

    @Override
    public Grade getOne(int id)
    {
        return gradeDao.qryOne(id);
    }

    @Override
    public boolean isExitGrade(String name)
    {
        return getGradeByName(name) != null;
    }

    @Override
    public Grade getGradeByName(String name)
    {
        return gradeDao.qryGradeByName(name);
    }

    @Override
    public Page getPageGrades(int pageIndex, int pageSize)
    {
        return gradeDao.qryGrades(pageIndex, pageSize);
    }

    @Override
    public Page getPageGrades(int pageIndex, int pageSize, String name)
    {
        return gradeDao.qryGrades(pageIndex, pageSize, name);
    }

    @Override
    public List<Grade> getGrades()
    {
        return gradeDao.qryGrades();
    }
}
