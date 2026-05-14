package com.bcnc.inditex.prices.domain.port.out;

import com.bcnc.inditex.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface PriceRepository {

    Optional<Price> findApplicable(Long brandId, Long productId, LocalDateTime applicationDate);
}
