package user.entity;

import user.annotations.Ignore;

public class User {
    @Ignore
    private String userName;
    private String userSurname;
    private int age;

    public User(String userName, String userSurname, int age) {
        this.userName = userName;
        this.userSurname = userSurname;
        this.age = age;
    }
    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", userSurname='" + userSurname + '\'' +
                ", age=" + age +
                '}';
    }
}
