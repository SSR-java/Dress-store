package org.example.dressstore.services.impls;

import org.example.dressstore.domains.Users;
import org.example.dressstore.exception.BusinessException;
import org.example.dressstore.helper.security.PasswordEncryption;
import org.example.dressstore.repo.UserRepository;
import org.example.dressstore.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository repository;

    @Autowired
    PasswordEncryption encryption;

    @Override
    public void register(Users user) {

        String encryptedPassword = null ;
        try {
            encryptedPassword = encryption.encrypt(user.getPassword());
        }catch (Exception exception){
            exception.printStackTrace();
        }
        user.setPassword(encryptedPassword);
        user.setRole("ADMIN_ROLE");
        repository.save(user);

    }

    @Override
    public Users login(String username, String password) {

        Users u = repository.findByEmail(username);
        if(u == null){
            System.out.println("User not found");
        }else {
            try {
                System.out.println(password.equals(encryption.decrypt(u.getPassword())));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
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
