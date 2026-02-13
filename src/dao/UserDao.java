package dao;

import models.User;

import java.util.List;

public interface UserDao {
    //    недействительное сохранение(Пользователь user);
    void save(User user);

    //Поиск пользователя по идентификатору(Длинный идентификатор);
    User findById(Long id);

    //  Поиск пользователя по Нику(Строковый никнейм);
    User findByNickName(String nickName);

    //Список<Пользователь> получить все();
    List<User> getAll();


}
