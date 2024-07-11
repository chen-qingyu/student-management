package stuscore.service.impl;

import stuscore.comm.Page;
import stuscore.dao.UserDao;
import stuscore.dao.impl.UserDaoImpl;
import stuscore.entity.User;
import stuscore.service.UserService;

/**
 * 用户信息处理业务层实现类
 */
public class UserServiceImpl implements UserService
{

    private final UserDao userDao = new UserDaoImpl();

    @Override
    public void add(User user)
    {

        userDao.add(user);
    }

    @Override
    public void update(User user)
    {

        userDao.update(user);
    }

    @Override
    public void delete(User user)
    {

        userDao.delete(user);
    }

    @Override
    public User getOne(int id)
    {

        return userDao.qryOne(id);
    }

    @Override
    public boolean isExitUser(String userName)
    {

        User user = getUserByName(userName);

        return user != null;
    }

    @Override
    public User getUserByName(String userName)
    {

        return userDao.qryUserByName(userName);
    }

    @Override
    public Page getPageUser(int pageIndex, int pageSize)
    {

        return userDao.qryPageUsers(pageIndex, pageSize);
    }

    @Override
    public Page getPageUser(int pageIndex, int pageSize, String userName)
    {

        return userDao.qryPageUsers(pageIndex, pageSize, userName);
    }

}
