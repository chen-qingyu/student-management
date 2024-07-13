package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.EProjectDao;
import stuscore.entity.EProject;

import java.util.List;

/**
 * 考试科目业务层
 */
public class EProjectService
{
    private final EProjectDao eProjectDao = new EProjectDao();

    public void add(EProject eProject)
    {
        eProjectDao.add(eProject);
    }

    public void update(EProject eProject)
    {
        eProjectDao.update(eProject);
    }

    public void delete(EProject eProject)
    {
        eProjectDao.delete(eProject);
    }

    public EProject getOne(int id)
    {
        return eProjectDao.qryOne(id);
    }

    public boolean isExitProjectByName(String name)
    {
        return getEProjectByName(name) != null;
    }

    public EProject getEProjectByName(String name)
    {
        return eProjectDao.qryEProjectByName(name);
    }

    public Page getPageEProjects(int pageIndex, int pageSize)
    {
        return eProjectDao.qryEProjects(pageIndex, pageSize);
    }

    public Page getPageEProjects(int pageIndex, int pageSize, String name)
    {
        return eProjectDao.qryEProjects(pageIndex, pageSize, name);
    }

    public List<EProject> getEProjects()
    {
        return eProjectDao.qryEProjects();
    }
}
