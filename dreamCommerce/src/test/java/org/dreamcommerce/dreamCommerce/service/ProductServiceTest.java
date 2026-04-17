package org.dreamcommerce.dreamCommerce.service;

import org.dreamcommerce.dreamCommerce.dtos.request.AddProductRequest;
import org.dreamcommerce.dreamCommerce.dtos.response.AddProductResponse;
import org.dreamcommerce.dreamCommerce.model.Product;
import org.dreamcommerce.dreamCommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class ProductServiceTest {

    @Test
    void testCanAddProducts(){
        AddProductRequest productRequest = new AddProductRequest();
        Product savedProduct = new Product();
        savedProduct.setId("xyz");

        ProductRepository productRepository = Mockito.mock(ProductRepository.class);
        ProductService productService = new ProductServiceImpl(productRepository);
        Mockito.when(productRepository.save(Mockito.any(Product.class))).thenReturn(savedProduct);
        AddProductResponse response = productService.addProduct(productRequest);
        assertNotNull(response);
        assertThat(response.getId()).isNotNull();
    }


//    private static void assertThatProductWasAdded(Asse)
}
