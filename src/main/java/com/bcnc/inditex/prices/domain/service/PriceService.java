package com.bcnc.inditex.prices.domain.service;

import com.bcnc.inditex.prices.domain.exception.PriceNotFoundException;
import com.bcnc.inditex.prices.domain.model.Price;
import com.bcnc.inditex.prices.domain.port.in.FindApplicablePriceUseCase;
import com.bcnc.inditex.prices.domain.port.out.PriceRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PriceService implements FindApplicablePriceUseCase {

    private final PriceRepository priceRepository;

    public PriceService(PriceRepository priceRepository) {
        this.priceRepository = priceRepository;
    }

    @Override
    public Price find(Long brandId, Long productId, LocalDateTime applicationDate) {
        return priceRepository.findApplicable(brandId, productId, applicationDate)
                .orElseThrow(() -> new PriceNotFoundException(brandId, productId, applicationDate));
    }
}
