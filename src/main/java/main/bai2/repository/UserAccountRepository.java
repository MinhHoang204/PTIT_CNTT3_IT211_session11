package main.bai2.repository;

import com.example.payment.entity.UserAccount;
import org.sprngframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUserId(Long userId);
}