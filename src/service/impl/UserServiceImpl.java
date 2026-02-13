package service.impl;

import dao.Impl.UserdaoImpl;
import dao.UserDao;
import exeption.UserNotFoundExeption;
import models.User;
import service.UserService;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UserServiceImpl implements UserService {
    private UserDao userDao = new UserdaoImpl();


    @Override
    public String addNewUser(User user) {
        userDao.save(user);
        return "User successfully added: " + user.getNickName();
    }


    @Override
    public User userUpdateById(Long id, String nickName, String password, String photo) {
        User user = userDao.findById(id);
        if (user == null) {
            throw new UserNotFoundExeption("User not found!");
        }
        user.setNickName(nickName);
        user.setPassword(password);
        user.setPhoto(photo);
        return user;
    }


    @Override
    public User searchByName(String nickName) {
        User user = userDao.findByNickName(nickName);
        if (user == null) {
            throw new UserNotFoundExeption("User not found!");
        }
        return user;
    }


    @Override
    public List<User> sortByAge(String order) {
        Comparator<User> comparator = Comparator.comparingInt(User::getAge);

        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }

        return userDao.getAll().stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }


    @Override
    public List<User> filter(String condition, int age) {
        if ("asc".equalsIgnoreCase(condition)) {
            return userDao.getAll().stream()
                    .filter(user -> user.getAge() > age)
                    .collect(Collectors.toList());
        } else {
            return userDao.getAll().stream()
                    .filter(user -> user.getAge() < age)
                    .collect(Collectors.toList());
        }
    }
}
