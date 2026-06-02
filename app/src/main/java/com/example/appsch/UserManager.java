package com.example.appsch;

public class UserManager {
    private static UserManager instance;
    private boolean isLoggedIn = false;
    private String userName = "Người dùng demo";
    private String userEmail = "user@demo.com";

    private UserManager() {}

    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public boolean isLoggedIn() {
        return isLoggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        isLoggedIn = loggedIn;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }
}