package com.example.product.controller;

import com.example.product.dto.ProductResponseDTO;
import com.example.product.service.ProductService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService service;

    @Test
    void getById_shouldReturnOk() throws Exception {

        Mockito.when(service.getById(1L))
                .thenReturn(new ProductResponseDTO(
                        1L,
                        "Laptop",
                        BigDecimal.valueOf(50000),
                        5,
                        "Electronics"));

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk());
    }
}