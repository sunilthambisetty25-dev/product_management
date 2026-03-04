package com.example.product.service;

import com.example.product.dto.ProductRequestDTO;
import com.example.product.dto.ProductResponseDTO;
import com.example.product.entity.Product;
import com.example.product.exception.ResourceNotFoundException;
import com.example.product.repository.ProductRepository;
import com.example.product.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductServiceImpl service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

   
    @Test
    void createProduct_success() {

        ProductRequestDTO request =
                new ProductRequestDTO("Laptop",
                        BigDecimal.valueOf(50000),
                        5,
                        "Electronics");

        when(repository.findByNameAndDeletedFalse("Laptop"))
                .thenReturn(Optional.empty());

        when(repository.save(any(Product.class)))
                .thenAnswer(invocation -> {
                    Product product = invocation.getArgument(0);
                    product.setId(1L);
                    return product;
                });

        ProductResponseDTO response = service.create(request);

        assertNotNull(response);
        assertEquals("Laptop", response.name());
        assertEquals(1L, response.id());

        verify(repository, times(1)).save(any(Product.class));
    }

  
    @Test
    void createProduct_duplicate_shouldThrowException() {

        ProductRequestDTO request =
                new ProductRequestDTO("Laptop",
                        BigDecimal.valueOf(50000),
                        5,
                        "Electronics");

        when(repository.findByNameAndDeletedFalse("Laptop"))
                .thenReturn(Optional.of(new Product()));

        assertThrows(IllegalArgumentException.class,
                () -> service.create(request));
    }

   
    @Test
    void getById_success() {

        Product product = Product.builder()
                .id(1L)
                .name("Mobile")
                .price(BigDecimal.valueOf(20000))
                .quantity(10)
                .category("Electronics")
                .deleted(false)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        ProductResponseDTO response = service.getById(1L);

        assertEquals("Mobile", response.name());
        assertEquals(20000, response.price().intValue());
    }

 
    @Test
    void getById_notFound_shouldThrowException() {

        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.getById(1L));
    }

   
    @Test
    void deleteProduct_shouldSetDeletedTrue() {

        Product product = Product.builder()
                .id(1L)
                .deleted(false)
                .build();

        when(repository.findById(1L))
                .thenReturn(Optional.of(product));

        service.delete(1L);

        assertTrue(product.isDeleted());
    }
}