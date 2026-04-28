package org.example.dressstore.services.impls;

import org.example.dressstore.domains.Users;
<<<<<<< HEAD
=======
import org.example.dressstore.security.PasswordEncryption;
>>>>>>> 5180551 (refactor(security): reorganize package structure and update imports)
import org.example.dressstore.repo.UserRepository;
import org.example.dressstore.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository repository;



    @Override
    public void register(Users user) {

        repository.save(user);

    }

    @Override
    public Users login(String username, String password) {

        return null;
    }

    @Override
    public Users getUserProfile(Integer id) {
        if(!repository.existsById(id)){
            System.out.println("User not found");
        }
        return repository.getReferenceById(id);
    }
}
