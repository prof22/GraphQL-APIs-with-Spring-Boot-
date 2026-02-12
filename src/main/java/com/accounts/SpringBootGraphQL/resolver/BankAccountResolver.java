package com.accounts.SpringBootGraphQL.resolver;

import com.accounts.SpringBootGraphQL.Service.BankAccountService;
import com.accounts.SpringBootGraphQL.models.BankAccount;
import com.accounts.SpringBootGraphQL.models.CreateAccountInput;
import com.accounts.SpringBootGraphQL.models.UpdateAccountInput;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class BankAccountResolver {
    private final BankAccountService service;

    public BankAccountResolver(BankAccountService service) {
        this.service = service;
    }

    @QueryMapping
    public List<BankAccount> accounts() {
        return service.getAllAccounts();
    }

    @QueryMapping
    public BankAccount account(@Argument UUID id) {
        return service.getAccountById(id);
    }

    @MutationMapping
    public BankAccount createAccount(@Argument CreateAccountInput input) {
        return service.createAccount(input);
    }

    @MutationMapping
    public BankAccount updateAccount(@Argument UUID id, @Argument UpdateAccountInput input) {
        return service.updateAccount(id, input);
    }

    @MutationMapping
    public boolean deleteAccount(@Argument UUID id) {
        return service.deleteAccount(id);
    }
}
