package com.accounts.SpringBootGraphQL.Service;


import com.accounts.SpringBootGraphQL.models.BankAccount;
import com.accounts.SpringBootGraphQL.models.CreateAccountInput;
import com.accounts.SpringBootGraphQL.models.UpdateAccountInput;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BankAccountService {

    private final List<BankAccount> accounts = new ArrayList<>();

    public List<BankAccount> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    public BankAccount getAccountById(UUID id) {
        return accounts.stream()
                .filter(account -> account.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public BankAccount createAccount(CreateAccountInput input) {
        BankAccount account = new BankAccount(input.getAccountNumber(), input.getBalance(), input.getOwnerName());
        accounts.add(account);
        return account;
    }

    public BankAccount updateAccount(UUID id, UpdateAccountInput input) {
        BankAccount account = getAccountById(id);
        if (account == null) {
            return null;
        }
        if (input.getBalance() != null) {
            account.setBalance(input.getBalance());
        }
        if (input.getOwnerName() != null) {
            account.setOwnerName(input.getOwnerName());
        }
        return account;
    }

    public boolean deleteAccount(UUID id) {
        return accounts.removeIf(account -> account.getId().equals(id));
    }

}
