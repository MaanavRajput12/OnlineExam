package com.example.onlineExam.Services;
import java.util.HashMap;
import java.util.Map;

import com.example.onlineExam.Models.User;

public class UserServices {
    private static final Map<String, User> users= new HashMap<>();

    static{
        users.put("demouser1", new User("demouser1", "1234"));
        users.put("demouser2",new User("demouser2", "5678"));
    }

    public static User authenticate(String username, String password){
        User user = users.get(username);
        if(user != null && user.checkPassword(password)){
            return user;
        }
        return null;
    }
}
