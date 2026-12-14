package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ClassDao;
import stuscore.dao.ExamDao;
import stuscore.dao.StudentDao;
import stuscore.model.Classroom;

import java.util.List;

/**
 * 班级信息业务层
 */
public class ClassService
{
    private final ClassDao classDao = new ClassDao();

    private final StudentDao studentDao = new StudentDao();

    private final ExamDao examDao = new ExamDao();

    public void add(Classroom classroom)
    {
        classDao.add(classroom);
    }

    public void update(Classroom classroom)
    {
        classDao.update(classroom);
    }

    /**
     * 删除班级，仍有学生或考试时返回 false
     */
    public boolean delete(Classroom classroom)
    {
        if (studentDao.qryCount("SELECT count(*) FROM student WHERE class_id = ?", classroom.getId()) > 0)
        {
            return false;
        }

        if (examDao.qryCount("SELECT count(*) FROM exam WHERE class_id = ?", classroom.getId()) > 0)
        {
            return false;
        }

        classDao.delete(classroom);

        return true;
    }

    public Classroom getOne(int id)
    {
        return classDao.selectById(id);
    }

    public boolean isExist(String college, String grade, String classroom)
    {
        return classDao.selectByFull(college, grade, classroom) != null;
    }

    public Page getPageClasses(int pageIndex, int pageSize)
    {
        return classDao.selectPage(pageIndex, pageSize);
    }

    public Page getPageClasses(int pageIndex, int pageSize, String name)
    {
        return classDao.selectPage(pageIndex, pageSize, name);
    }

    public List<Classroom> getClasses()
    {
        return classDao.selectPage();
    }
}
