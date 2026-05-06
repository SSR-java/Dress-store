package org.example.dressstore.services;

import org.example.dressstore.domains.Users;

public interface UserService  {

    void login(String username,  String password);

    void register(Users user);

    Users getUserProfile(Integer id);

}
