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
        users.add(new User("Аглая", "Ловит бабочек", 15, 0));
        users.add(new User("Джонатан", "Пишет песни", 55, 1));
        users.add(new User("Пикассо", "Пишет картины", 40, 2));
        users.add(new User("Наталия", "Отдыхает", 30, 0));
    }
}