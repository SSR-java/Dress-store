package org.example.dressstore.services;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dressstore.domains.Users;

public interface UserService  {

    void login(String username,  String password ,  HttpServletRequest request);

    void register(Users user);

    Users getUserProfile(Integer id);

}
