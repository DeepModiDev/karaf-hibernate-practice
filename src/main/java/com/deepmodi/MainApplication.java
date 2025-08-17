package com.deepmodi;

import com.deepmodi.dao.UserDao;
import com.deepmodi.model.User;

import java.util.List;

public class MainApplication {
    public static void main(String[] args) {
        UserDao dao = new UserDao();

        try{
            User user = new User("Deep Modi", "deepmodi2022@gmail.com", "deepmodi2022");
            dao.save(user);
            System.out.println("User saved successfully.");

            // Find all users
            List<User> users = dao.findAll();
            System.out.println("Users: "+users);

        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
