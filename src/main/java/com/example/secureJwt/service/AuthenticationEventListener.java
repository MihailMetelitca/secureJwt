package com.example.secureJwt.service;


import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.event.AuthenticationFailureBadCredentialsEvent;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthenticationEventListener {

    private final LoginBlockedService loginBlockedService;

    @org.springframework.context.event.EventListener
    public void onAuthenticationSuccess(AuthenticationSuccessEvent event){
        String username = event.getAuthentication().getName();
        loginBlockedService.loginSucceeded(username);
    }


    @org.springframework.context.event.EventListener
    public void onAuthenticationFailure(AuthenticationFailureBadCredentialsEvent event) {
        String username = (String) event.getAuthentication().getPrincipal();
        loginBlockedService.loginFailed(username);
    }
}
