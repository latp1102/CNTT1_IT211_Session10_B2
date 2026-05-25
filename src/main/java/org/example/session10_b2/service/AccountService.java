package org.example.session10_b2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.session10_b2.model.dto.CreateAccountRequest;
import org.example.session10_b2.model.entity.User;
import org.example.session10_b2.model.entity.UserAccount;
import org.example.session10_b2.repository.UserAccountRepository;
import org.example.session10_b2.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {
    @Autowired
    private UserRepository userRepository;
    public UserAccountRepository userAccountRepository;
    public UserAccount createAccount(CreateAccountRequest createAccountRequest) {
        User user = userRepository.findById(createAccountRequest.getUserId())
                .orElseThrow(() -> {
                    log.warn("ko tìm thấy userId={}", createAccountRequest.getUserId());
                    return new RuntimeException("ko tìm thấy người dùng");
                });
        UserAccount userAccount = new UserAccount();
        userAccount.setUser(user);
        userAccount.setBalance(createAccountRequest.getBalance());
        UserAccount save = userAccountRepository.save(userAccount);
        log.info("Tạo tài khoản thành công cho userId={}", createAccountRequest.getUserId());
        return save;
    }

}
