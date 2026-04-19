package pl.lodz.p.edu.springbootjsp_2026.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.lodz.p.edu.springbootjsp_2026.model.Account;
import pl.lodz.p.edu.springbootjsp_2026.model.Student;
import pl.lodz.p.edu.springbootjsp_2026.repository.AccountRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/accounts")
public class AccountRESTController {
    private AccountRepository accountRepository;

    @Autowired
    public AccountRESTController(AccountRepository accountRepository){
        this.accountRepository = accountRepository;
    }

    @GetMapping
    public List<Account> findAllAccounts(){return accountRepository.findAll();}

    @GetMapping("/{id}")
    public Optional<Account> findTeamById(@PathVariable long id){return accountRepository.findById(id);}

    @PostMapping
    public ResponseEntity<Account> addAccount(@RequestBody Account account) {
        accountRepository.save(account);
        return new ResponseEntity<>(account, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAllAccounts() {
        accountRepository.deleteAll();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Account> deleteAccount(@PathVariable long id) {
        Optional<Account> account = accountRepository.findById(id);
        if(account.isEmpty()){
            System.out.println("Account not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        accountRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping
    public ResponseEntity<Void> replaceAccountCollection(@RequestBody List<Account> accounts) {
        accountRepository.deleteAll();
        accountRepository.saveAll(accounts);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(@RequestBody Account account,
                                           @PathVariable long id) {

        Optional<Account> optionalAccount = accountRepository.findById(id);

        if (optionalAccount.isPresent()) {
            Account existingAccount = optionalAccount.get();
            existingAccount.setAccountName(account.getAccountName());
            existingAccount.setStudent(account.getStudent());
            accountRepository.save(existingAccount);

            return new ResponseEntity<>(existingAccount, HttpStatus.OK);
        } else {
            accountRepository.save(account);

            return new ResponseEntity<>(account, HttpStatus.CREATED);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Account> updatePartOfAccount(@RequestBody Map<String, Object> updates, @PathVariable long id) {
        Optional<Account> optionalAccount = accountRepository.findById(id);
        if(optionalAccount.isEmpty()){
            System.out.println("Account not found");
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        Account existingAccount = optionalAccount.get();
        partialUpdate(existingAccount,updates);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    private void partialUpdate(Account account, Map<String, Object> updates) {
        if(updates.containsKey("accountName")) {
            account.setAccountName((String) updates.get("accountName"));
        }
        if(updates.containsKey("student")){
            account.setStudent((Student) updates.get("student"));
        }
        accountRepository.save(account);
    }
}
