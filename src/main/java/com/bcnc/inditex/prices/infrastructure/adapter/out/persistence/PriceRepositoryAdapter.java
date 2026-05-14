package com.bcnc.inditex.prices.infrastructure.adapter.out.persistence;

import com.bcnc.inditex.prices.domain.model.Price;
import com.bcnc.inditex.prices.domain.port.out.PriceRepository;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public class PriceRepositoryAdapter implements PriceRepository {

    private final PriceJpaRepository jpaRepository;

    public PriceRepositoryAdapter(PriceJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Price> findApplicable(Long brandId, Long productId, LocalDateTime applicationDate) {
        return jpaRepository
                .findTopByBrandProductAndDate(brandId, productId, applicationDate, Limit.of(1))
                .map(PriceJpaEntity::toDomain);
    }
}
