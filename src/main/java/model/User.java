package model;

public class User {
    private String userName;
    private String password;
    private String role;

//    Определяем конструктор
    public User(String userName, String password, String role) {
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

//  стандартный геттер
    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public static User[] getAll() {
        User[] userList = new User[]{new User("Terminator", "Terminator123", "admin"),
        new User("Turtle", "TurtleTurtle", "user"),
        new User("Cucumber", "Cucucumber", "user"),
        new User("Kabachok", "Kabachok2007", "user")
        };

//      Заполнить и вернуть всех пользователей (3-4)
        return userList;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
}
