package stuscore.service;

import stuscore.comm.Page;
import stuscore.dao.ETypeDao;
import stuscore.entity.EType;

import java.util.List;

/**
 * 考试类型信息业务层
 */
public class ETypeService
{
    private final ETypeDao eTypeDao = new ETypeDao();

    public void add(EType eType)
    {
        eTypeDao.add(eType);
    }

    public void update(EType eType)
    {
        eTypeDao.update(eType);
    }

    public void delete(EType eType)
    {
        eTypeDao.delete(eType);
    }

    public EType getOne(int id)
    {
        return eTypeDao.qryOne(id);
    }

    public boolean isExitTypeByName(String name)
    {
        return getETypeByName(name) != null;
    }

    public EType getETypeByName(String name)
    {
        return eTypeDao.qryETypeByName(name);
    }

    public Page getPageETypes(int pageIndex, int pageSize)
    {
        return eTypeDao.qryETypes(pageIndex, pageSize);
    }

    public Page getPageETypes(int pageIndex, int pageSize, String name)
    {
        return eTypeDao.qryETypes(pageIndex, pageSize, name);
    }

    public List<EType> getETypes()
    {
        return eTypeDao.qryETypes();
    }
}
