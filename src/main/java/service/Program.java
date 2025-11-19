package service;

import model.User;

/*
    Описываем основной сценарий программы в зависимости от роли
 */
public class Program {
    public void doProgram(User user) {
        if (user.getRole().equals("admin")) {
            System.out.println("Добро пожаловать, администратор!");
        } else {
            System.out.println("Добро пожаловать, пользователь!");

        }
    }
}
