package com.example.uniclub10.services;

import com.example.uniclub10.request.SignInRequest;
import org.springframework.stereotype.Service;

public interface AuthenticationServices {
    String checkLogin(SignInRequest signInRequest);
}
