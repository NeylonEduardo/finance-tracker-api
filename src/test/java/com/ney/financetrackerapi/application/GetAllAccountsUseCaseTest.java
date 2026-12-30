package com.ney.financetrackerapi.application;

import com.ney.financetrackerapi.enums.AccountType;
import com.ney.financetrackerapi.model.AccountEntity;
import com.ney.financetrackerapi.repository.AccountRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class GetAllAccountsUseCaseTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountRepository repository;

    @Test
    void should_have_list_account() throws Exception {
        AccountEntity entity = repository.save(
                new AccountEntity
                        (
                                "Nubank",
                                AccountType.DIGITAL_WALLET,
                                new BigDecimal("3000.00")
                        )
        );

        UUID id = entity.getId().id();

        mockMvc.perform(get("/finance/accounts"))
                .andExpect(status().isOk())
                .andExpect(jsonPath(
                        "$.content[?(@.id == '%s')].name",
                        id.toString()
                ).value("Nubank"))
                .andExpect(jsonPath(
                        "$.content[?(@.id == '%s')].type",
                        id.toString()
                ).value("DIGITAL_WALLET"))
                .andExpect(jsonPath(
                        "$.content[?(@.id == '%s')].accountBalance",
                        id.toString()
                ).value(3000.00));
    }
}