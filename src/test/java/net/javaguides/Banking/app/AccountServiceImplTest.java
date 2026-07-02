package net.javaguides.Banking.app;
import net.javaguides.Banking.app.dto.AccountDto;
import net.javaguides.Banking.app.entity.Account;
import net.javaguides.Banking.app.repository.AccountRepository;
import net.javaguides.Banking.app.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
    class AccountServiceImplTest {

        @Mock
        private AccountRepository accountRepository;

        @InjectMocks
        private AccountServiceImpl accountService;

        @Test
        void shouldGetAccountById() {

            Account account =
                    new Account(
                            1L,
                            "Deeksha",
                            1000.0
                    );

            when(accountRepository.findById(1L))
                    .thenReturn(Optional.of(account));

            AccountDto result =
                    accountService.getAccountById(1L);

            assertEquals(1L, result.getId());
            assertEquals("Deeksha",
                    result.getAccountHolderName());
            assertEquals(1000.0,
                    result.getBalance());

            verify(accountRepository)
                    .findById(1L);
        }
    }

