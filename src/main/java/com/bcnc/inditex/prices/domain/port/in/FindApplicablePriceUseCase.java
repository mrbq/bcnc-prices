package com.bcnc.inditex.prices.domain.port.in;

import com.bcnc.inditex.prices.domain.model.Price;

import java.time.LocalDateTime;

public interface FindApplicablePriceUseCase {

    Price find(Long brandId, Long productId, LocalDateTime applicationDate);
}
