package JAVA6.LAB7.repository;
import JAVA6.LAB7.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepository extends JpaRepository<Account, String> {}