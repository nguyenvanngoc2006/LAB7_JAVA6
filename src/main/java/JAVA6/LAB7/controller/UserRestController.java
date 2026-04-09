package JAVA6.LAB7.controller;

import JAVA6.LAB7.entity.Account;
import JAVA6.LAB7.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/rest/users")
public class UserRestController {

    @Autowired
    AccountRepository accountRepo;

    @GetMapping
    public List<Account> getAll() { return accountRepo.findAll(); }

    @PostMapping
    public Account create(@RequestBody Account account) { return accountRepo.save(account); }

    @PutMapping("/{username}")
    public Account update(@PathVariable("username") String username, @RequestBody Account account) {
        return accountRepo.save(account);
    }

    @DeleteMapping("/{username}")
    public void delete(@PathVariable("username") String username) { accountRepo.deleteById(username); }
}