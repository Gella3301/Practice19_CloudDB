package com.example.practice19;


import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    public static List<User> users = new ArrayList<>();

    public UserStaticInfo() {
        if (users.isEmpty()) {
            AddUsersInList();
        }
    }

    private void AddUsersInList() {
        users.add(new User("Иван", "Я устал", 19, 0));
        users.add(new User("Иван", "Я устал", 19, 1));
        users.add(new User("Иван", "Я устал", 19, 2));
        users.add(new User("Иван", "Я устал", 19, 0));
    }
}