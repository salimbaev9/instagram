package service;

import models.User;

import java.util.List;

public interface UserService {
    //Строка Добавления нового пользователя(User user);
    String addNewUser(User user);

    //Обновление пользователя по идентификатору (Длинный идентификатор, Строковый псевдоним, Строковый пароль, Строковая фотография);
    User userUpdateById(Long id, String nickName, String password, String photo);


    //Сортировка списка<Пользователь>(порядок строк);
    List<User> sortByAge(String order);

    //Поиск Пользователя по Имени(Строковый псевдоним);
    User searchByName(String nickName);

    //Фильтр списка<Пользователь>(строковое условие,int возраст);
    List<User> filter(String condition, int age);
}


