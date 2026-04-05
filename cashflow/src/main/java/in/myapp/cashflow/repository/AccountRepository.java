package in.myapp.cashflow.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import in.myapp.cashflow.entity.Account;

public interface AccountRepository  extends JpaRepository<Account, Long> {
    Optional<Account> findByUserid(Long userId);
    Boolean existsByUserid(Long userId);
}
