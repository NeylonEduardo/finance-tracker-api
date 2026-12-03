package com.ney.financetrackerapi.model;

import com.ney.financetrackerapi.domain.AccountId;
import com.ney.financetrackerapi.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.util.Assert;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "account")
public class AccountEntity {

    @EmbeddedId
    private AccountId id;

    private String name;

    @Enumerated(value = EnumType.STRING)
    private AccountType type;

    private BigDecimal accountBalance;

    public AccountEntity(String name, AccountType type, BigDecimal accountBalance) {
        Assert.notNull(name, "Name is mandatory");
        Assert.notNull(type, "Type is mandatory");
        Assert.notNull(accountBalance, "Balance is mandatory");

        this.id = new AccountId();
        this.name = name;
        this.type = type;
        this.accountBalance = accountBalance;
    }
}