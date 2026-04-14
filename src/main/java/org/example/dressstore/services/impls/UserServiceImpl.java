package org.example.dressstore.services.impls;

import org.example.dressstore.domains.Users;
import org.example.dressstore.services.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public void register(Users user) {

    }

    @Override
    public Users login(String username, String password) {

        return null;
    }

    @Override
    public Users getUserProfile(Integer id) {
        Users user = new Users();
        return user;
    }
}
