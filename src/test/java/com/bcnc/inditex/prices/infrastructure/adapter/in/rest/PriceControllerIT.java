package com.bcnc.inditex.prices.infrastructure.adapter.in.rest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PriceControllerIT {

    private static final String ENDPOINT = "/api/v1/prices";
    private static final long BRAND_ZARA = 1L;
    private static final long PRODUCT = 35455L;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void test1_at10onDay14_returnsPriceList1() throws Exception {
        expectPrice("2020-06-14T10:00:00", 1, 35.50,
                "2020-06-14T00:00:00", "2020-12-31T23:59:59");
    }

    @Test
    void test2_at16onDay14_returnsPriceList2() throws Exception {
        expectPrice("2020-06-14T16:00:00", 2, 25.45,
                "2020-06-14T15:00:00", "2020-06-14T18:30:00");
    }

    @Test
    void test3_at21onDay14_returnsPriceList1() throws Exception {
        expectPrice("2020-06-14T21:00:00", 1, 35.50,
                "2020-06-14T00:00:00", "2020-12-31T23:59:59");
    }

    @Test
    void test4_at10onDay15_returnsPriceList3() throws Exception {
        expectPrice("2020-06-15T10:00:00", 3, 30.50,
                "2020-06-15T00:00:00", "2020-06-15T11:00:00");
    }

    @Test
    void test5_at21onDay16_returnsPriceList4() throws Exception {
        expectPrice("2020-06-16T21:00:00", 4, 38.95,
                "2020-06-15T16:00:00", "2020-12-31T23:59:59");
    }

    @Test
    void returnsNotFoundWhenNoApplicablePrice() throws Exception {
        mockMvc.perform(get(ENDPOINT)
                        .param("brandId", String.valueOf(BRAND_ZARA))
                        .param("productId", String.valueOf(PRODUCT))
                        .param("applicationDate", "2019-01-01T00:00:00"))
                .andExpect(status().isNotFound());
    }

    @Test
    void returnsBadRequestWhenParameterMissing() throws Exception {
        mockMvc.perform(get(ENDPOINT)
                        .param("brandId", String.valueOf(BRAND_ZARA))
                        .param("productId", String.valueOf(PRODUCT)))
                .andExpect(status().isBadRequest());
    }

    private void expectPrice(String applicationDate,
                             int expectedPriceList,
                             double expectedPrice,
                             String expectedStart,
                             String expectedEnd) throws Exception {
        ResultActions result = mockMvc.perform(get(ENDPOINT)
                .param("brandId", String.valueOf(BRAND_ZARA))
                .param("productId", String.valueOf(PRODUCT))
                .param("applicationDate", applicationDate));

        result.andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(PRODUCT))
                .andExpect(jsonPath("$.brandId").value(BRAND_ZARA))
                .andExpect(jsonPath("$.priceList").value(expectedPriceList))
                .andExpect(jsonPath("$.price").value(expectedPrice))
                .andExpect(jsonPath("$.currency").value("EUR"))
                .andExpect(jsonPath("$.startDate").value(expectedStart))
                .andExpect(jsonPath("$.endDate").value(expectedEnd));
    }
}
