package stuscore.service.impl;

import stuscore.comm.Page;
import stuscore.dao.EProjectDao;
import stuscore.dao.impl.EProjectDaoImpl;
import stuscore.entity.EProject;
import stuscore.service.EProjectService;

import java.util.List;

/**
 * 考试科目业务层实现类
 */
public class EProjectServiceImpl implements EProjectService
{
    private final EProjectDao eProjectDao = new EProjectDaoImpl();

    @Override
    public void add(EProject eProject)
    {
        eProjectDao.add(eProject);
    }

    @Override
    public void update(EProject eProject)
    {
        eProjectDao.update(eProject);
    }

    @Override
    public void delete(EProject eProject)
    {
        eProjectDao.delete(eProject);
    }

    @Override
    public EProject getOne(int id)
    {
        return eProjectDao.qryOne(id);
    }

    @Override
    public boolean isExitProjectByName(String name)
    {
        return getEProjectByName(name) != null;
    }

    @Override
    public EProject getEProjectByName(String name)
    {
        return eProjectDao.qryEProjectByName(name);
    }

    @Override
    public Page getPageEProjects(int pageIndex, int pageSize)
    {
        return eProjectDao.qryEProjects(pageIndex, pageSize);
    }

    @Override
    public Page getPageEProjects(int pageIndex, int pageSize, String name)
    {
        return eProjectDao.qryEProjects(pageIndex, pageSize, name);
    }

    @Override
    public List<EProject> getEProjects()
    {
        return eProjectDao.qryEProjects();
    }
}
