package org.example.dressstore.services.impls;

import jakarta.servlet.http.HttpServletRequest;
import org.example.dressstore.domains.Users;
import org.example.dressstore.repo.UserRepository;
import org.example.dressstore.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository repository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;



    @Override
    public void register(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        repository.save(user);

    }

    @Override
    public void login(String username, String password, HttpServletRequest request) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authentication);

        SecurityContextHolder.setContext(context);

        request.getSession(true)
                .setAttribute("SPRING_SECURITY_CONTEXT", context);
    }

    @Override
    public Users getUserProfile(Integer id) {
        if(!repository.existsById(id)){
            System.out.println("User not found");
        }
        return repository.getReferenceById(id);
    }
}
