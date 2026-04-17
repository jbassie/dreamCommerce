package org.dreamcommerce.dreamCommerce.service;


import lombok.RequiredArgsConstructor;
import org.dreamcommerce.dreamCommerce.dtos.request.AddProductRequest;
import org.dreamcommerce.dreamCommerce.dtos.response.AddProductResponse;
import org.dreamcommerce.dreamCommerce.model.Product;
import org.dreamcommerce.dreamCommerce.repository.ProductRepository;
import org.modelmapper.ModelMapper;


@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public AddProductResponse addProduct(AddProductRequest productRequest) {
        ModelMapper modelMapper = new ModelMapper();
        Product product =  modelMapper.map(productRequest, Product.class);
        Product savedProduct = productRepository.save(product);

        return modelMapper.map(savedProduct, AddProductResponse.class);
    }
}
