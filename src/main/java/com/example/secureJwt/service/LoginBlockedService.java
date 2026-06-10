package com.example.secureJwt.service;


import com.example.secureJwt.model.User;
import com.example.secureJwt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoginBlockedService {
    private final UserRepository userRepository;
    private static final int MAX_ATTEMPTS = 5;


    public void loginFailed(String username) {
        User user = userRepository.findByUsername(username).orElse(null);
        if (user != null) {
            int attempts = user.getFailedAttempts() + 1;
            userRepository.updateFailedAttempts(username, attempts);

            if (attempts >= MAX_ATTEMPTS) {
                lockAccount(username);
                log.warn("Аккаунт {} заблокирован после неудачной попытки входа {} количество попыток", username, attempts);
            }
            log.info("Ошибка входа для user: {}. Попытки: {}", username, attempts);


        }

    }


    public void loginSucceeded(String username) {
        userRepository.updateFailedAttempts(username, 0);
        log.info("Авторизация успешна с user {}", username);
    }

    public void lockAccount(String username) {
        userRepository.updateAccountLockStatus(username, false);
        log.warn("Аккаунт {} был заблокирован", username);
    }

    public void unLockAccount(String username) {
        userRepository.updateAccountLockStatus(username, true);
        userRepository.updateFailedAttempts(username, 0);
        log.info("Аккаунт {} был разблокирован", username);
    }


}
