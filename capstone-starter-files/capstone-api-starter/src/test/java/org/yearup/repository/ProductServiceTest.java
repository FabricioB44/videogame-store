package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import org.yearup.service.ProductService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest
{
    @Test
    void search_shouldReturnAllProducts_whenNoFiltersProvided()
    {
        ProductRepository productRepository = mock(ProductRepository.class);
        ProductService productService = new ProductService(productRepository);

        Product featuredProduct = new Product();
        featuredProduct.setProductId(1);
        featuredProduct.setName("Featured Game");
        featuredProduct.setFeatured(true);

        Product nonFeaturedProduct = new Product();
        nonFeaturedProduct.setProductId(2);
        nonFeaturedProduct.setName("Non-Featured Game");
        nonFeaturedProduct.setFeatured(false);

        when(productRepository.findAll())
                .thenReturn(List.of(featuredProduct, nonFeaturedProduct));

        List<Product> result = productService.search(null, null, null, null);

        assertEquals(2, result.size());
        assertTrue(result.contains(featuredProduct));
        assertTrue(result.contains(nonFeaturedProduct));
    }
}