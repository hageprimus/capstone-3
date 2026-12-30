package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void search_whenAllFiltersAreNull_returnsAll62Products() {

        // Arrange: Simulate 62 products in the repository
        List<Product> products = new ArrayList<>();

        for (int i = 0; i < 62; i++) {
            products.add(mock(Product.class));
        }

        when(productRepository.findAll()).thenReturn(products);

        // Act: Search without filters
        List<Product> result = productService.search(
                null,
                null,
                null,
                null
        );

        // Assert: Verify all 62 products are returned
        assertNotNull(result);
        assertEquals(62, result.size(),
                "Search should return all 62 products");

        assertEquals(products, result,
                "Search should return all products without filtering");

        // Verify repository interaction
        verify(productRepository, times(1)).findAll();
        verifyNoMoreInteractions(productRepository);
    }
}