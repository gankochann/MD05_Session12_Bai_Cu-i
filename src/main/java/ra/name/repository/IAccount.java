package ra.name.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.name.model.Account;

public interface IAccount extends JpaRepository<Account,Long> {
public Account findAccountByUsername(String username);
}
