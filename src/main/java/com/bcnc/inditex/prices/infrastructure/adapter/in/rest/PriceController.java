package com.bcnc.inditex.prices.infrastructure.adapter.in.rest;

import com.bcnc.inditex.prices.domain.port.in.FindApplicablePriceUseCase;
import com.bcnc.inditex.prices.infrastructure.adapter.in.rest.dto.PriceResponse;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/prices")
public class PriceController {

    private final FindApplicablePriceUseCase findApplicablePrice;

    public PriceController(FindApplicablePriceUseCase findApplicablePrice) {
        this.findApplicablePrice = findApplicablePrice;
    }

    @GetMapping
    public PriceResponse getApplicablePrice(
            @RequestParam("brandId") Long brandId,
            @RequestParam("productId") Long productId,
            @RequestParam("applicationDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime applicationDate
    ) {
        return PriceResponse.from(findApplicablePrice.find(brandId, productId, applicationDate));
    }
}
