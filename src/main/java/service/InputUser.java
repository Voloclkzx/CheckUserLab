package service;

import java.util.Scanner;
import model.User;


public class InputUser {

    public User checkUser() {
        /*
        1. Ввод логина (exit - отказ от ввода)
        2. Ввод пароля
        3. Проверка логина и пароля по "базе данных" - массив User[]
        4. Есди нашли в массиве пользователя с указанным логином и паролем,
        то возвращаем его, иначе return null
         */

        System.out.println("Введите логин, либо введите \"exit\", чтобы завершить программу: ");
        Scanner scanner = new Scanner(System.in);
        String login = scanner.nextLine();
        System.out.println("Введите пароль, либо введите \"exit\", чтобы завершить программу: ");
        String password = scanner.nextLine();
        if (login.equals("exit") || password.equals("exit")) {
            return null;
        }
        for (User user : User.getAll()) {
            if (proverkaLoginPassword(login, password, user)) {
                return user;
            }
        }
        return null;
//        else {
//            for (User user : getAll()) {
//                if (user.getUserName().equals(login) && user.getPassword().equals(password)) {
//                    return user;
//                }
//            }
//            return null;


    }
    boolean proverkaLoginPassword(String login, String password, User user) {
        if (user.getUserName().equals(login) && user.getPassword().equals(password)) {
                return true;
        }
        return false;
    }
}
