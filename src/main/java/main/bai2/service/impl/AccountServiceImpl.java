package main.bai2.service.impl;


import com.example.payment.dto.CreateAccountRequest;
import com.example.payment.entity.User;
import com.example.payment.entity.UserAccount;
import com.example.payment.repository.UserAccountRepository;
import com.example.payment.repository.UserRepository;
import com.example.payment.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @Override
    public UserAccount createAccount(CreateAccountRequest request) {

        log.info(
                "Khởi tạo tài khoản: userId={}, balance={}",
                request.getUserId(),
                request.getBalance()
        );

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn(
                            "Không tìm thấy user để tạo account: userId={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User không tồn tại");
                });

        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();

        log.info(
                "Tạo account thành công cho userId={}",
                user.getId()
        );
        return accountRepository.save(account);
    }
}