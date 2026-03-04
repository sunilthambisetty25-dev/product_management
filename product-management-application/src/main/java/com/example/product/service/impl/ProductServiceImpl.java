package com.example.product.service.impl;

import com.example.product.dto.*;
import com.example.product.entity.Product;
import com.example.product.exception.ResourceNotFoundException;
import com.example.product.repository.ProductRepository;
import com.example.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public ProductResponseDTO create(ProductRequestDTO request) {

        repository.findByNameAndDeletedFalse(request.name())
                .ifPresent(p -> {
                	throw new IllegalArgumentException("Product already exists");
                });

        Product product = Product.builder()
                .name(request.name())
                .price(request.price())
                .quantity(request.quantity())
                .category(request.category())
                .build();

        return mapToResponse(repository.save(product));
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDTO getById(Long id) {

        Product product = repository.findById(id)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        return mapToResponse(product);
    }

    @Override
    public Page<ProductResponseDTO> getAll(int page, int size, String sort) {

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(sort));

        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        product.setName(request.name());
        product.setPrice(request.price());
        product.setQuantity(request.quantity());
        product.setCategory(request.category());

        return mapToResponse(product);
    }

    @Override
    public ProductResponseDTO patch(Long id, ProductRequestDTO request) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        if (request.name() != null)
            product.setName(request.name());

        if (request.price() != null)
            product.setPrice(request.price());

        if (request.quantity() != null)
            product.setQuantity(request.quantity());

        if (request.category() != null)
            product.setCategory(request.category());

        return mapToResponse(product);
    }

    @Override
    public void delete(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product not found"));

        product.setDeleted(true);
    }

    private ProductResponseDTO mapToResponse(Product product) {

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory()
        );
    }
}