package stuscore.service;

import stuscore.comm.Page;
import stuscore.comm.Password;
import stuscore.dao.UserDao;
import stuscore.model.User;

/**
 * 用户信息处理业务层
 */
public class UserService
{
    private final UserDao userDao = new UserDao();

    public void add(User user)
    {
        user.setPassword(Password.hash(user.getPassword()));

        userDao.add(user);
    }

    public void update(User user)
    {
        if (!Password.isHashed(user.getPassword()))
        {
            user.setPassword(Password.hash(user.getPassword()));
        }

        userDao.update(user);
    }

    public void delete(User user)
    {
        userDao.delete(user);
    }

    public User getOne(int id)
    {
        return userDao.qryOne(id);
    }

    public boolean isExitUser(String userName)
    {
        return getUserByName(userName) != null;
    }

    public User getUserByName(String userName)
    {
        return userDao.qryUserByName(userName);
    }

    public Page getPageUser(int pageIndex, int pageSize)
    {
        return userDao.qryPageUsers(pageIndex, pageSize);
    }

    public Page getPageUser(int pageIndex, int pageSize, String userName)
    {
        return userDao.qryPageUsers(pageIndex, pageSize, userName);
    }
}
