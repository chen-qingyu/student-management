package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.EProjectDao;
import stuscore.dao.ETypeDao;
import stuscore.dao.ExamDao;
import stuscore.dao.GradeDao;
import stuscore.entity.EProject;
import stuscore.entity.EType;
import stuscore.entity.Exam;
import stuscore.entity.Grade;

import java.util.Map;

/**
 * 考试信息业务层
 */
public class ExamService
{
    private final ExamDao examDao = new ExamDao();

    private final ETypeDao eTypeDao = new ETypeDao();

    private final EProjectDao eProjectDao = new EProjectDao();

    private final GradeDao gradeDao = new GradeDao();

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
        return examDao.qryOne(id);
    }

    public Page getPageExams(int pageIndex, int pageSize)
    {
        Page page = examDao.qryExams(pageIndex, pageSize);

        for (Map<String, Object> map : page.getData())
        {
            int etId = (int) map.get("etid");
            int epId = (int) map.get("epid");
            int gId = (int) map.get("gid");

            EType eType = eTypeDao.qryOne(etId);
            EProject eProject = eProjectDao.qryOne(epId);
            Grade grade = gradeDao.qryOne(gId);

            if (eType != null && eProject != null && grade != null)
            {
                map.put("tname", eType.getName());
                map.put("pname", eProject.getName());
                map.put("gname", grade.getName());
            }
        }

        return page;
    }

    public Page getPageExams(int pageIndex, int pageSize, String name)
    {
        Page page = examDao.qryExams(pageIndex, pageSize, name);

        for (Map<String, Object> map : page.getData())
        {
            int etId = (int) map.get("etid");
            int epId = (int) map.get("epid");
            int gId = (int) map.get("gid");

            EType eType = eTypeDao.qryOne(etId);
            EProject eProject = eProjectDao.qryOne(epId);
            Grade grade = gradeDao.qryOne(gId);

            map.put("tname", eType.getName());
            map.put("pname", eProject.getName());
            map.put("gname", grade.getName());
        }

        return page;
    }
}
