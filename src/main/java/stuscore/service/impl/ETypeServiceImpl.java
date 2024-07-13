package stuscore.service.impl;

import stuscore.comm.Page;
import stuscore.dao.ETypeDao;
import stuscore.dao.impl.ETypeDaoImpl;
import stuscore.entity.EType;
import stuscore.service.ETypeService;

import java.util.List;

/**
 * 考试类型信息业务层实现类
 */
public class ETypeServiceImpl implements ETypeService
{
    private final ETypeDao eTypeDao = new ETypeDaoImpl();

    @Override
    public void add(EType eType)
    {
        eTypeDao.add(eType);
    }

    @Override
    public void update(EType eType)
    {
        eTypeDao.update(eType);
    }

    @Override
    public void delete(EType eType)
    {
        eTypeDao.delete(eType);
    }

    @Override
    public EType getOne(int id)
    {
        return eTypeDao.qryOne(id);
    }

    @Override
    public boolean isExitTypeByName(String name)
    {
        return getETypeByName(name) != null;
    }

    @Override
    public EType getETypeByName(String name)
    {
        return eTypeDao.qryETypeByName(name);
    }

    @Override
    public Page getPageETypes(int pageIndex, int pageSize)
    {
        return eTypeDao.qryETypes(pageIndex, pageSize);
    }

    @Override
    public Page getPageETypes(int pageIndex, int pageSize, String name)
    {
        return eTypeDao.qryETypes(pageIndex, pageSize, name);
    }

    @Override
    public List<EType> getETypes()
    {
        return eTypeDao.qryETypes();
    }
}
