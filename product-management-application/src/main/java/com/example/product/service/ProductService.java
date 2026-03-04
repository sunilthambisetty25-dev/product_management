package com.example.product.service;

import com.example.product.dto.*;
import org.springframework.data.domain.Page;

public interface ProductService {

    ProductResponseDTO create(ProductRequestDTO request);

    ProductResponseDTO getById(Long id);

    Page<ProductResponseDTO> getAll(int page, int size, String sort);

    ProductResponseDTO update(Long id, ProductRequestDTO request);

    ProductResponseDTO patch(Long id, ProductRequestDTO request);

    void delete(Long id);
}