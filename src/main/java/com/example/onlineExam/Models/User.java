package com.example.onlineExam.Models;

public class User {
    private final String username;
    private String password;

    public User(String username, String password){
        this.username= username;
        this.password= password;
    }

    public String getUsername() {return username;}
    public void setPassword(String password){this.password=password;}

    public boolean checkPassword(String password){
        return this.password.equals(password);
    }


}
