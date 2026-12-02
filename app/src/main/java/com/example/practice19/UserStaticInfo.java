package com.example.practice19;


import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    public final static String POSITION = "position";
    public final static String USERS_SIGN_IN_INFO = "UsersSignInInfo";
    public final static String USERS_PROFILE_INFO = "UsersProfileInfo";
    public final static String PASSWORD = "password";
    public final static String PROFILE_ID = "profileId";
    public final static String NAME = "name";
    public final static String AGE = "age";
    public final static String STATE = "state";
    public final static String APP_PREFERENCES = "APP_PREFERENCES";
    public final static String LOGIN = "login";
    public static String profileId;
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