package com.example.uniclub10.services.imp;

import com.example.uniclub10.entity.Users;
import com.example.uniclub10.repository.UserRepository;
import com.example.uniclub10.request.SignInRequest;
import com.example.uniclub10.services.AuthenticationServices;
import com.example.uniclub10.utils.JWTHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationServicesImp implements AuthenticationServices {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTHelper jWTHelper;

    @Override
    public String checkLogin(SignInRequest signInRequest) {
        String token = "";
        Optional<Users> optionalUsers = userRepository.findByEmail(signInRequest.getEmail());
        if (optionalUsers.isPresent()) {
            Users user = optionalUsers.get();

            if (passwordEncoder.matches(signInRequest.getPassword(), user.getPassword())) {
                // Nếu đúng trả ra token
                token = jWTHelper.generateToken("ROLE_ADMIN");
            }

        }

        return token;
    }
}
