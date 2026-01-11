package org.main.handlingsecurity.service;


import lombok.RequiredArgsConstructor;
import org.main.handlingsecurity.model.User;
import org.main.handlingsecurity.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepo userRepository;
    private final PasswordEncoder passwordEncoder; // inject PasswordEncoder bean

    public void registerUser(String fName, String lName, String username, String password) throws Exception {
        //if user already exists
        User existingUser = userRepository.findByUsername(username);
        if (existingUser != null){
            throw new Exception("User already exists!");
        }

        //else
        User user = new User();
        user.setFName( fName);
        user.setLName( lName);
        user.setUsername( username);
        // set the password as encoded password using bcrypt encoder bean(password encoder)
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");

        userRepository.save(user);


    }

}
