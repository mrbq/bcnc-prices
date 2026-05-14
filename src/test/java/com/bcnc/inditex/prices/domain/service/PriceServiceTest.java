package com.bcnc.inditex.prices.domain.service;

import com.bcnc.inditex.prices.domain.exception.PriceNotFoundException;
import com.bcnc.inditex.prices.domain.model.Price;
import com.bcnc.inditex.prices.domain.port.out.PriceRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Currency;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PriceServiceTest {

    private final PriceRepository repository = mock(PriceRepository.class);
    private final PriceService service = new PriceService(repository);

    @Test
    void returnsPriceWhenRepositoryFindsApplicable() {
        LocalDateTime applicationDate = LocalDateTime.of(2020, 6, 14, 10, 0);
        Price expected = new Price(
                1L, 35455L, 1, 0,
                LocalDateTime.of(2020, 6, 14, 0, 0),
                LocalDateTime.of(2020, 12, 31, 23, 59, 59),
                new BigDecimal("35.50"),
                Currency.getInstance("EUR")
        );
        when(repository.findApplicable(eq(1L), eq(35455L), eq(applicationDate)))
                .thenReturn(Optional.of(expected));

        Price actual = service.find(1L, 35455L, applicationDate);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void throwsWhenRepositoryReturnsEmpty() {
        when(repository.findApplicable(any(), any(), any())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.find(1L, 35455L, LocalDateTime.now()))
                .isInstanceOf(PriceNotFoundException.class);
    }
}
