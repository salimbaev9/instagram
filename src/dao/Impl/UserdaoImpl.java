package dao.Impl;

import dao.UserDao;
import database.DATABASE;
import models.User;

import java.util.List;

public class UserdaoImpl implements UserDao {

    @Override
    public void save(User user) {
        DATABASE.users.add(user);
    }

    @Override
    public User findById(Long id) {
        for (User user : DATABASE.users) {
            if (user.getId().equals(id)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public User findByNickName(String nickName) {
        for (User user : DATABASE.users) {
            if (user.getNickName().equalsIgnoreCase(nickName)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<User> getAll() {
        return DATABASE.users;
    }
}
